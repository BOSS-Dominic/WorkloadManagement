package com.mbj.workload.controller;

import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.R;
import com.mbj.workload.bean.Station;
import com.mbj.workload.bean.User;
import com.mbj.workload.service.CourseService;
import com.mbj.workload.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class CourseController {

    @Autowired
    private CourseService courseService;

    // 日志
    Logger log = LoggerFactory.getLogger(UserController.class);

    @RequestMapping(value = "/course/list", method = {RequestMethod.GET})
    public String list(@RequestParam("no") Integer num,
                       @RequestParam(value = "size", defaultValue = "10") Integer size,
                       HttpServletRequest request) {

        PageInfo<Course> courses = courseService.selectAll(num, size);
        request.setAttribute("courses", courses);
        return "admin/course";
    }

    @RequestMapping(value = "/course/add_view", method = {RequestMethod.GET})
    public String add_view() {
        return "admin/course_add";
    }

    @ResponseBody
    @RequestMapping(value = "/course/delete", method = {RequestMethod.GET})
    public Map<String, String> delete(@RequestParam("sid") String sid) {
        Integer id = Integer.parseInt(sid);
        Boolean flag = courseService.deleteById(id);
        Map<String, String> map = new HashMap<>();
        if (flag) {
            map.put("code", "200");
            map.put("msg", "删除成功！");
            return map;
        }
        map.put("code", "400");
        map.put("msg", "删除失败");
        return map;
    }

    @ResponseBody
    @RequestMapping(value = "/course/update", method = {RequestMethod.GET})
    public R update(@RequestParam("sid") String sid,
                    @RequestParam("opencoursename") String opencoursename,
                    @RequestParam("courseid") String courseId,
                    @RequestParam("coursename") String courseName,
                    @RequestParam("coursetype") String coursetype,
                    @RequestParam("teachername") String teacherName,
                    @RequestParam("classname") String className,
                    @RequestParam("classpersonnumber") String classPersonNumber,
                    @RequestParam("worktime") String workTime,
                    @RequestParam("worktimeinfact") String workTimeInfact,
                    @RequestParam("concentratedordispersion") String concentratedordispersion,
                    @RequestParam("insideoroutside") String insideoroutside,
                    @RequestParam("workside") String workside,
                    @RequestParam("isbase") String isbase,
                    @RequestParam("note") String note) {
        Course s = new Course();
        s.setSid(Integer.parseInt(sid));
        s.setOpencoursename(opencoursename);
        s.setCourseid(courseId);
        s.setCoursename(courseName);
        s.setCoursetype(coursetype);
        s.setTeachername(teacherName);
        s.setClassname(className);
        s.setClasspersonnumber(classPersonNumber);
        s.setWorktime(workTime);
        s.setWorktimeinfact(workTimeInfact);
        s.setConcentratedordispersion(concentratedordispersion);
        s.setInsideoroutside(insideoroutside);
        s.setWorkside(workside);
        s.setIsbase(isbase);
        s.setNote(note);
        if (courseService.updateById(s) == 1) {
            return R.ok("修改成功");
        }
        return R.error("修改失败");
    }

    @ResponseBody
    @RequestMapping(value = "/course/add", method = {RequestMethod.GET})
    public R add(@RequestParam("sid") String sid,
                 @RequestParam("opencoursename") String opencoursename,
                 @RequestParam("courseid") String courseId,
                 @RequestParam("coursename") String courseName,
                 @RequestParam("coursetype") String coursetype,
                 @RequestParam("teachername") String teacherName,
                 @RequestParam("classname") String className,
                 @RequestParam("classpersonnumber") String classPersonNumber,
                 @RequestParam("worktime") String workTime,
                 @RequestParam("worktimeinfact") String workTimeInfact,
                 @RequestParam("concentratedordispersion") String concentratedordispersion,
                 @RequestParam("insideoroutside") String insideoroutside,
                 @RequestParam("workside") String workside,
                 @RequestParam("isbase") String isbase,
                 @RequestParam("note") String note) {

        Course s = new Course();
        s.setSid(Integer.valueOf(sid));
        s.setOpencoursename(opencoursename);
        s.setCourseid(courseId);
        s.setCoursename(courseName);
        s.setCoursetype(coursetype);
        s.setTeachername(teacherName);
        s.setClassname(className);
        s.setClasspersonnumber(classPersonNumber);
        s.setWorktime(workTime);
        s.setWorktimeinfact(workTimeInfact);
        s.setConcentratedordispersion(concentratedordispersion);
        s.setInsideoroutside(insideoroutside);
        s.setWorkside(workside);
        s.setIsbase(isbase);
        s.setNote(note);

        if (courseService.add(s)) {
            return R.ok("添加成功！");
        }
        return R.error("添加失败！");
    }

    @RequestMapping(value = "/course/search", method = {RequestMethod.GET})
    public String search(@RequestParam("kw") String kw,
                         HttpServletRequest request){
        List<Course> courses;
        if(kw == null || kw.equals("")) {
            courses = courseService.selectAll();

        } else {
            courses = courseService.search(kw);
        }
        request.setAttribute("courses", courses);
        return "admin/course_search";
    }
}
