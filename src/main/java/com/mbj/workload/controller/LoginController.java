package com.mbj.workload.controller;

import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.Login;
import com.mbj.workload.bean.Result;
import com.mbj.workload.bean.User;
import com.mbj.workload.service.CourseService;
import com.mbj.workload.service.UserLoginService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class LoginController {

    private static final Logger log = LoggerFactory.getLogger(LoginController.class);

    @Autowired
    private UserLoginService userLoginService;

    @Autowired
    private CourseService courseService;

    @RequestMapping(value = "/register", method = RequestMethod.GET)
    public String register() {
        return "register";
    }

    @RequestMapping(value = "/exit", method = RequestMethod.GET)
    public String exit(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:login.html";
    }

    /**
     * 表单登录：校验账号、密码与所选身份，登录成功后写入会话用户。
     */
    @RequestMapping(value = "/Login", method = RequestMethod.POST)
    public String login(HttpServletRequest request,
                        @RequestParam("userName") String userName,
                        @RequestParam("passWord") String passWord,
                        @RequestParam("type") String type) {
        if (!StringUtils.hasText(userName) || !StringUtils.hasText(passWord) || !StringUtils.hasText(type)) {
            request.setAttribute("err", "用户名或密码不能为空");
            log.warn("登录失败：用户名或密码为空");
            return "error";
        }
        Integer requestedType = parseType(type);
        if (requestedType == null) {
            request.setAttribute("err", "身份类型错误！");
            return "error";
        }
        User user = userLoginService.searchPerson(userName.trim(), requestedType);
        if (user == null) {
            request.setAttribute("err", "用户不存在");
            return "error";
        }
        if (!passWord.equals(user.getPassword())) {
            request.setAttribute("err", "密码错误！");
            return "error";
        }
        String actualType = user.getType();
        HttpSession session = request.getSession();
        if ("1".equals(actualType)) {
            // 学生：只读查看课程与工作量
            List<Course> list = courseService.selectAll();
            request.setAttribute("list", list);
            session.setAttribute("user", user);
            return "student/index";
        }
        if ("2".equals(actualType)) {
            // 教师：可在后台查看，部分管理按钮由页面按 type==2 隐藏
            session.setAttribute("user", user);
            session.setAttribute("type", 2);
            return "redirect:/admin";
        }
        if ("3".equals(actualType)) {
            // 管理员
            session.setAttribute("user", user);
            return "redirect:/admin";
        }
        request.setAttribute("err", "身份类型错误！");
        return "error";
    }

    /**
     * JSON 登录接口：校验账号、密码与身份后返回用户类型。
     */
    @ResponseBody
    @RequestMapping(value = "/api/login", method = RequestMethod.POST)
    public Result loginApi(HttpServletRequest request, @RequestBody Login login) {
        if (login == null || !StringUtils.hasText(login.getUsername())
                || !StringUtils.hasText(login.getPassword()) || login.getType() == null) {
            return Result.error("用户名或密码不能为空！");
        }
        Integer requestedType = login.getType();
        if (requestedType < 1 || requestedType > 3) {
            return Result.error("身份类型错误！");
        }
        User user = userLoginService.searchPerson(login.getUsername().trim(), requestedType);
        if (user == null) {
            return Result.error("用户不存在！");
        }
        if (!login.getPassword().equals(user.getPassword())
                || !requestedType.toString().equals(user.getType())) {
            return Result.error("密码错误或身份错误！");
        }
        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        if ("2".equals(user.getType())) {
            session.setAttribute("type", 2);
        }
        return Result.success("", user.getType());
    }

    private static Integer parseType(String type) {
        try {
            int value = Integer.parseInt(type.trim());
            return (value >= 1 && value <= 3) ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}