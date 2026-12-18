package com.mbj.workload.controller;

import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.Person;
import com.mbj.workload.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    //学生首页显示课程信息
    @RequestMapping(value = "/viewAllCoursetoExcel", method = {RequestMethod.GET})
    public String viewAllCoursetoExcel(HttpServletRequest request) {
        try {
            List<Course> list = new ArrayList<Course>();
            list = studentService.searchAllCourse();

            request.setAttribute("list", list);
        } catch (Exception e) {

        }

        return "Selectcourse";
    }

    // 新增人员信息
    @ResponseBody
    @RequestMapping(value = "/addPersonInfo", method = {RequestMethod.GET})
    public String addPersonInfo(HttpServletRequest request
            , @RequestParam("code") String code, @RequestParam("name") String name, @RequestParam("type") String type, @RequestParam("password") String password
            , @RequestParam("isDelete") String isDelete, @RequestParam("text") String text, @RequestParam("item") String item, @RequestParam("gender") String gender
    ) {
        try {
            if (type.equals("学生")) {
                type = "1";
            } else if (type.equals("教师")) {
                type = "2";
            } else if (type.equals("管理员")) {
                type = "3";
            } else {
                type = "1";
            }

            if (isDelete.equals("有效")) {
                isDelete = "1";
            } else {
                isDelete = "0";
            }

            Person p = new Person();
            p.setCode(code);
            p.setName(name);
            p.setType(type);
            p.setPassword(password);
            p.setIsDelete(isDelete);
            p.setText(text);
            p.setItem(item);
            p.setGender(gender);
            studentService.addPersonInfo(p);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "adminindex";
    }

}
