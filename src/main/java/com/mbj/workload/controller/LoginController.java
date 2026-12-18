package com.mbj.workload.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.mbj.workload.bean.*;
import com.mbj.workload.service.CourseService;
import com.mbj.workload.service.StudentService;
import com.mbj.workload.service.UserService;
import com.mysql.cj.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.mbj.workload.service.UserLoginService;

import java.util.ArrayList;
import java.util.List;


@Controller
public class LoginController {
    @Autowired
    private UserLoginService userLoginService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    // 日志
    Logger log = LoggerFactory.getLogger(LoginController.class);

    @RequestMapping(value = "/register", method = {RequestMethod.GET})
    public String register() {
        return "register";
    }

    @RequestMapping(value = "/exit", method = {RequestMethod.GET})
    public String exit(HttpServletRequest request) {
        HttpSession session = request.getSession();
        session.removeAttribute("type");
        session.invalidate();
        return "redirect:login.html";
    }

    // 登录功能
    @RequestMapping(value = "/Login", method = {RequestMethod.POST})
    public String Login(HttpServletRequest request,
                        @RequestParam("userName") String userName,
                        @RequestParam("passWord") String passWord,
                        @RequestParam("type") String type) {
        if (!StringUtils.isEmptyOrWhitespaceOnly(userName)
                && !StringUtils.isEmptyOrWhitespaceOnly(passWord) && !StringUtils.isEmptyOrWhitespaceOnly(type)) {
            // 用户名密码 用户类型不为空时
            HttpSession session = request.getSession();
            try {
                User p;
                if (type.equals("1")) {
                    p = userLoginService.searchPerson(userName, 1);
                } else if(type.equals("2")) {
                    p = userLoginService.searchPerson(userName, 2);
                } else {
                    p = userLoginService.searchPerson(userName, 3);
                }
                //用户名密码匹配
                if(p != null) {
                    if (p.getPassword().equals(passWord)) {
                        if (p.getType().equals("1")) {
                            //学生
                            try {
                                List<Course> list = courseService.selectAll();
                                request.setAttribute("list", list);
                                session.setAttribute("user", p);
                            } catch (Exception e) {
                            }
                            return "student/index";
                        } else if (p.getType().equals("2")) {//教师
                            try {
                                List<Course> list = new ArrayList<Course>();
                                list = studentService.searchAllCourse();
                                request.setAttribute("list", list);
                                session.setAttribute("user", p);
                            } catch (Exception e) {
                            }
                            request.getSession().setAttribute("type", 2);
                            return "redirect:/admin";
                        } else if (p.getType().equals("3")) {//管理员
                            try {
                                List<Course> list = new ArrayList<Course>();
                                list = studentService.searchAllCourse();
                                request.setAttribute("list", list);
                                session.setAttribute("user", p);
                            } catch (Exception e) {
                            }
                            return "redirect:/admin";
                        } else {
                            request.setAttribute("err", "身份类型错误！");
                        }
                    } else {
                        request.setAttribute("err", "密码错误！");
                    }
                } else {
                    request.setAttribute("err", "用户不存在");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            request.setAttribute("err", "用户名或密码不能为空");
            log.error("用户名或密码为空,请重新输入");
        }return "error";
    }

    /**
     * （新）登录接口
     *
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "/api/login", method = {RequestMethod.POST})
    public Result loginAPI(HttpServletRequest request,
                           @RequestBody Login login) {
        if (!StringUtils.isEmptyOrWhitespaceOnly(login.getUsername())
                && !StringUtils.isEmptyOrWhitespaceOnly(login.getPassword()) && !StringUtils.isEmptyOrWhitespaceOnly(login.getPassword())) {
            User p = userLoginService.searchPerson(login.getUsername(), 1);
            if (p.getType().equals("1") && login.getType().equals("1")) {
                return Result.success("", "1");
            } else if (p.getType().equals("2") && login.getType().equals("2")) {
                request.getSession().setAttribute("type", 2);
                return Result.success("", "2");
            } else if (p.getType().equals("3") && login.getType().equals("3")) {
                return Result.success("", "3");
            } else {
                return Result.error("密码错误或身份错误！");
            }
        }
        return Result.error("用户名或密码不能为空！");
    }

}