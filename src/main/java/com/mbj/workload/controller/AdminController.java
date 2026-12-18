package com.mbj.workload.controller;

import com.mbj.workload.bean.*;
import com.mbj.workload.dao.UserDao;
import com.mbj.workload.service.CourseService;
import com.mbj.workload.service.UserService;
import com.mbj.workload.service.WorkloadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private WorkloadService workloadService;

    @Autowired
    private UserService userService;

    @Autowired
    private CourseService courseService;

    @RequestMapping(value = "/admin", method = RequestMethod.GET)
    public String index(HttpServletRequest request) {
        AdminIndex index = new AdminIndex();
        List<User> users = userService.selectAll();
        List<CourseCount> courseCounts = workloadService.selectByClassType();
        List<InstituteCount> instituteCounts = workloadService.selectByInstitute();
        List<Course> courses = courseService.selectLatest();
        //统计课程类型工作量
        String[] labels1 = new String[courseCounts.size()];
        Double[] data1 = new Double[courseCounts.size()];
        for (int i = 0; i < courseCounts.size(); i++) {
            labels1[i] = courseCounts.get(i).getCourseName();
            data1[i] = courseCounts.get(i).getWork();
        }
        ChartData courseChartData = new ChartData();
        courseChartData.setLabels(labels1);
        courseChartData.setData(data1);

        // 统计学院工作量
        String[] labels2 = new String[instituteCounts.size()];
        Double[] data2 = new Double[instituteCounts.size()];
        for (int i = 0; i < instituteCounts.size(); i++) {
            labels2[i] = instituteCounts.get(i).getInstituteName();
            data2[i] = instituteCounts.get(i).getWork();
        }
        ChartData instituteChartData = new ChartData();
        instituteChartData.setLabels(labels2);
        instituteChartData.setData(data2);

        index.setUserCount(users.size());
        index.setTeacherCount(userService.selectTeacherCount());
        index.setInstituteCount(courseService.selectInstituteCount());
        index.setCourseTypeCount(courseService.selectAllCount());
        index.setInstituteWorkload(instituteChartData);
        index.setClassWorkload(courseChartData);
        index.setList(courses);

        request.setAttribute("data", index);
        return "admin/index";
    }

    @RequestMapping(value = "/admin/change_pwd", method = RequestMethod.GET)
    public String changePwd() {
        return "admin/change_pwd";
    }

    @ResponseBody
    @RequestMapping(value = "/admin/change", method = RequestMethod.GET)
    public R change(@RequestParam("oldPwd") String oldPwd,
                    @RequestParam("newPwd") String newPwd,
                    @RequestParam("userId") Integer userId,
                    @RequestParam("userType") String userType) {
        User user = userService.selectByIdAndType(userId, userType);
        if (!user.getPassword().equals(oldPwd)) {
            return R.error("密码错误");
        }
        user.setPassword(newPwd);
        if (user.getType().equals("2")) {
            if (userService.updateTeacher(user) > 0) {
                return R.ok("修改成功！");
            }
        } else if (user.getType().equals("3")) {
            if (userService.updateAdmin(user) > 0) {
                return R.ok("修改成功！");
            }
        } else {
            return R.error("身份类型异常");
        }
        return R.error();
    }

}
