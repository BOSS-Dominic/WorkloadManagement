package com.mbj.workload.controller;

import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.CourseCount;
import com.mbj.workload.bean.InstituteCount;
import com.mbj.workload.bean.TeacherCount;
import com.mbj.workload.poi.excel.ExcelExportUtil;
import com.mbj.workload.poi.excel.ExcelImportUtil;
import com.mbj.workload.service.WorkloadService;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class WorkloadController {

    private static final Logger log = LoggerFactory.getLogger(WorkloadController.class);

    @Autowired
    private WorkloadService workloadService;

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
    public String exportView() {
        return "admin/workload_export";
    }

    @RequestMapping(value = "/workload/view/import", method = {RequestMethod.GET})
    public String importView() {
        return "admin/workload_import";
    }

    @RequestMapping(value = "/workload/export/all", method = {RequestMethod.GET})
    public void exportAllCourse(HttpServletResponse response) throws IOException {
        writeExcel(response, "AllCourse.xls", Course.class, workloadService.selectAll());
    }

    @RequestMapping(value = "/workload/export/teacher", method = {RequestMethod.GET})
    public void exportTeacher(HttpServletResponse response) throws IOException {
        writeExcel(response, "CalculateByTeacher.xls", TeacherCount.class, workloadService.selectByTeacher());
    }

    @RequestMapping(value = "/workload/export/institute", method = {RequestMethod.GET})
    public void exportInstitute(HttpServletResponse response) throws IOException {
        writeExcel(response, "CalculateByInstitute.xls", InstituteCount.class, workloadService.selectByInstitute());
    }

    @RequestMapping(value = "/workload/export/class", method = {RequestMethod.GET})
    public void exportClass(HttpServletResponse response) throws IOException {
        writeExcel(response, "CalculateByClassType.xls", CourseCount.class, workloadService.selectByClassType());
    }

    /**
     * 通过浏览器上传 Excel 文件并导入课程信息，已存在的课程代码计入 fail。
     */
    @ResponseBody
    @RequestMapping(value = "/workload/import", method = {RequestMethod.POST})
    public Map<String, Object> importCourse(@RequestParam("file") MultipartFile file) {
        int success = 0;
        int fail = 0;
        Map<String, Object> result = new HashMap<>();
        if (file == null || file.isEmpty()) {
            result.put("success", 0);
            result.put("fail", 0);
            result.put("message", "请选择要导入的 Excel 文件");
            return result;
        }
        try (InputStream in = file.getInputStream()) {
            List<?> courseList = ExcelImportUtil.importExcel(in, Course.class);
            if (courseList != null) {
                for (Object item : courseList) {
                    if (!(item instanceof Course)) {
                        continue;
                    }
                    if (workloadService.addCourse((Course) item)) {
                        success++;
                    } else {
                        fail++;
                    }
                }
            }
        } catch (Exception e) {
            log.error("导入课程 Excel 失败", e);
            result.put("success", success);
            result.put("fail", fail);
            result.put("message", "导入失败：" + e.getMessage());
            return result;
        }
        result.put("success", success);
        result.put("fail", fail);
        result.put("message", "导入完成：成功 " + success + " 条，已存在 " + fail + " 条");
        return result;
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

    /**
     * 将 Excel 直接写入 HTTP 响应流，浏览器触发下载，不再落地到服务器磁盘。
     */
    private void writeExcel(HttpServletResponse response, String fileName, Class<?> sheetClass, List<?> data)
            throws IOException {
        Workbook workbook = ExcelExportUtil.exportWorkbook(sheetClass, data);
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");
        OutputStream out = response.getOutputStream();
        ExcelExportUtil.writeWorkbook(workbook, out);
        out.flush();
    }
}