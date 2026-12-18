package com.mbj.workload.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import javax.servlet.http.HttpServletRequest;

import com.mbj.workload.bean.*;
import com.mbj.workload.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.mbj.workload.service.StudentService;
import com.mbj.workload.poi.excel.ExcelExportUtil;
import com.mbj.workload.poi.excel.ExcelImportUtil;

/**
 * @author yyj
 */
@Controller
public class UserController {

    // old
    @Autowired
    private StudentService studentService;

    @Autowired
    private UserService userService;

    // 日志
    Logger log = LoggerFactory.getLogger(UserController.class);

    @RequestMapping(value = "/user/list", method = {RequestMethod.GET})
    public String list(HttpServletRequest request) {
        List<User> users = userService.selectAll();
        request.setAttribute("users", users);
        return "admin/user";
    }

    @ResponseBody
    @RequestMapping(value = "/user/add", method = {RequestMethod.GET})
    public R add(@RequestParam("code") String code,
                 @RequestParam("name") String name,
                 @RequestParam("type") String type,
                 @RequestParam("password") String password,
                 @RequestParam("isDelete") String isDelete,
                 @RequestParam("text") String text,
                 @RequestParam("item") String item,
                 @RequestParam("gender") String gender) {

        User p = new User();
        p.setCode(code);
        p.setName(name);
        p.setType(type);
        p.setPassword(password);
        p.setIsDelete(isDelete);
        p.setText(text);
        p.setItem(item);
        p.setGender(gender);

        if (isDelete.equals("有效")) {
            isDelete = "1";
        } else {
            isDelete = "0";
        }

        if (type.equals("学生")) {
            type = "1";
            if (userService.addStudent(p) > 0) {
                return R.ok("添加成功");
            }
        } else if (type.equals("教师")) {
            type = "2";
            if (userService.addTeacher(p) > 0) {
                return R.ok("添加成功");
            }
        } else if (type.equals("管理员")) {
            type = "3";
            if (userService.addAdmin(p) > 0) {
                return R.ok("添加成功");
            }
        } else {
            type = "1";
            if (userService.addStudent(p) > 0) {
                return R.ok("添加成功");
            }
        }

        return R.error("添加失败！");
    }

    @ResponseBody
    @RequestMapping(value = "/user/delete", method = {RequestMethod.GET})
    public R delete(@RequestParam("sid") String sid,
                    @RequestParam("type") String type) {

        if (sid != null && sid != "") {
            Integer id = Integer.parseInt(sid);

            if (type.equals("教师") || type.equals("2")) {
                if (userService.deleteTeacher(Integer.valueOf(sid)) > 0) {
                    return R.ok("删除成功！");
                }
            } else if (type.equals("管理员") || type.equals("3")) {
                if (userService.deleteAdmin(Integer.valueOf(sid)) > 0) {
                    return R.ok("删除成功！");
                }
            } else {
                if (userService.deleteStudent(Integer.valueOf(sid)) > 0) {
                    return R.ok("删除成功！");
                }
            }
            return R.error("删除失败！");
        }
        return R.error("sid不能为空！");
    }

    @ResponseBody
    @RequestMapping(value = "/user/update", method = {RequestMethod.GET})
    public R update(@RequestParam("sid") String sid,
                    @RequestParam("code") String code,
                    @RequestParam("name") String name,
                    @RequestParam("type") String type,
                    @RequestParam("password") String password,
                    @RequestParam("isDelete") String isDelete,
                    @RequestParam("text") String text,
                    @RequestParam("item") String item,
                    @RequestParam("gender") String gender) {
        if (sid != null && sid != "") {
            if (isDelete.equals("有效")) {
                isDelete = "1";
            } else if (isDelete.equals("无效")) {
                isDelete = "0";
            }

            User p = new User();
            p.setId(Integer.valueOf(sid));
            p.setCode(code);
            p.setName(name);
            p.setType(type);
            p.setPassword(password);
            p.setIsDelete(isDelete);
            p.setText(text);
            p.setItem(item);
            p.setGender(gender);
            if (type.equals("教师") || type.equals("2")) {
                if (userService.updateTeacher(p) > 0) {
                    return R.ok("修改成功！");
                }
            } else if (type.equals("管理员") || type.equals("3")) {
                if (userService.updateAdmin(p) > 0) {
                    return R.ok("修改成功！");
                }
            } else {
                if (userService.updateStudent(p) > 0) {
                    return R.ok("修改成功！");
                }
            }
            return R.error("修改失败！");
        }
        return R.error("sid不能为空！");
    }

    @RequestMapping(value = "/user/search", method = {RequestMethod.GET})
    public String search(@RequestParam("kw") String kw,
                         HttpServletRequest request){
        List<User> users;
        if(kw == null || kw.equals("")) {
            users = userService.selectAll();

        } else {
            users = userService.search(kw);
        }
        request.setAttribute("users", users);
        return "admin/user";
    }
}
