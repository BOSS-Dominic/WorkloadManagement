package com.mbj.workload.controller;

import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.CourseCount;
import com.mbj.workload.bean.InstituteCount;
import com.mbj.workload.bean.TeacherCount;
import com.mbj.workload.poi.excel.ExcelExportUtil;
import com.mbj.workload.poi.excel.ExcelImportUtil;
import com.mbj.workload.service.WorkloadService;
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
public class WorkloadController {

    @Autowired
    private WorkloadService workloadService;

    // 日志
    Logger log = LoggerFactory.getLogger(UserController.class);

    @RequestMapping(value = "/workload/list", method = {RequestMethod.GET})
    public String list(@RequestParam("no") Integer num,
                       @RequestParam(value = "size", defaultValue = "10") Integer size,
                       HttpServletRequest request) {

        PageInfo<Course> workload = workloadService.selectAll(num, size);
        request.setAttribute("workload", workload);

        return "admin/workload";
    }

    @RequestMapping(value = "/workload/institute/list", method = {RequestMethod.GET})
    public String listByInstitute(HttpServletRequest request) {

        List<InstituteCount> workload = workloadService.selectByInstitute();
        request.setAttribute("workload", workload);

        return "admin/workload_ins";
    }

    @RequestMapping(value = "/workload/teacher/list", method = {RequestMethod.GET})
    public String listByTeacher(HttpServletRequest request) {

        List<TeacherCount> workload = workloadService.selectByTeacher();
        request.setAttribute("workload", workload);

        return "admin/workload_tea";
    }

    @RequestMapping(value = "/workload/class/list", method = {RequestMethod.GET})
    public String listByClass(HttpServletRequest request) {

        List<CourseCount> workload = workloadService.selectByClassType();
        request.setAttribute("workload", workload);

        return "admin/workload_cla";
    }

    @RequestMapping(value = "/workload/view/export", method = {RequestMethod.GET})
    public String exportView(){
        return "admin/workload_export";
    }

    @RequestMapping(value = "/workload/view/import", method = {RequestMethod.GET})
    public String importView(){
        return "admin/workload_import";
    }

    @RequestMapping(value = "/workload/export/all", method = {RequestMethod.GET})
    public String exportAllCourse(HttpServletRequest request) {
        try {
            List<Course> list = workloadService.selectAll();
            String filePath = "D:\\AllCourse.xls";
            ExcelExportUtil.exportToFile(filePath, list);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "admin/workload_export";
    }

    @RequestMapping(value = "/workload/export/teacher", method = {RequestMethod.GET})
    public String exportTeacher(HttpServletRequest request) {
        List<TeacherCount> teacherCounts = workloadService.selectByTeacher();
        String filePath = "D:\\CalculateByTeacher.xls";
        ExcelExportUtil.exportToFile(filePath, teacherCounts);
        return "admin/workload_export";
    }

    @RequestMapping(value = "/workload/export/institute", method = {RequestMethod.GET})
    public String exportInstitute(HttpServletRequest request) {
        List<InstituteCount> instituteCounts = workloadService.selectByInstitute();
        String filePath = "D:\\CalculateByInstitute.xls";
        ExcelExportUtil.exportToFile(filePath, instituteCounts);
        return "admin/workload_export";
    }

    @RequestMapping(value = "/workload/export/class", method = {RequestMethod.GET})
    public String exportClass(HttpServletRequest request) {
        List<CourseCount> courseCounts = workloadService.selectByClassType();
        String filePath = "D:\\CalculateByClassType.xls";
        ExcelExportUtil.exportToFile(filePath, courseCounts);
        return "admin/workload_export";
    }

    @ResponseBody
    @RequestMapping(value = "/workload/import", method = {RequestMethod.GET})
    public Map<String, Integer> importCourse(HttpServletRequest request) {
        int success = 0;
        int fail = 0;
        try {
            String path = "D:\\Course.xls";
            @SuppressWarnings("unchecked")
            List<Course> CourseList = (List<Course>) ExcelImportUtil
                    .importExcel(path, Course.class);
            for (Course s : CourseList) {
                boolean b = workloadService.addCourse(s);
                if (b) {
                    success++;
                } else {
                    fail++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        Map<String, Integer> map = new HashMap<>();
        map.put("success", success);
        map.put("fail", fail);
        return map;
    }

    @RequestMapping(value = "/workload/course/search", method = {RequestMethod.GET})
    public String courseSearch(@RequestParam("kw") String kw,
                       HttpServletRequest request) {
        List<Course> workload = workloadService.searchCourse(kw);
        request.setAttribute("workload", workload);
        return "admin/workload_s";
    }

    @RequestMapping(value = "/workload/institute/search", method = {RequestMethod.GET})
    public String instituteSearch(@RequestParam("kw") String kw,
                                  HttpServletRequest request) {
        List<InstituteCount> workload = workloadService.searchInstitute(kw);
        request.setAttribute("workload", workload);
        return "admin/workload_ins";
    }

    @RequestMapping(value = "/workload/teacher/search", method = {RequestMethod.GET})
    public String teacherSearch(@RequestParam("kw") String kw,
                                HttpServletRequest request) {
        List<TeacherCount> workload = workloadService.searchTeacher(kw);
        request.setAttribute("workload", workload);
        return "admin/workload_tea";
    }

    @RequestMapping(value = "/workload/class/search", method = {RequestMethod.GET})
    public String classSearch(@RequestParam("kw") String kw,
                              HttpServletRequest request) {
        List<CourseCount> workload = workloadService.searchClassType(kw);
        request.setAttribute("workload", workload);
        return "admin/workload_cla";
    }

}
