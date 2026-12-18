package com.mbj.workload.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.CourseCount;
import com.mbj.workload.bean.InstituteCount;
import com.mbj.workload.bean.TeacherCount;
import com.mbj.workload.dao.CourseDao;
import com.mbj.workload.service.WorkloadService;
import com.mbj.workload.service.calc.WorkloadCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 工作量查询与汇总服务：计算规则全部委托给 {@link WorkloadCalculator}，本类只负责取数与分组汇总。
 */
@Service
public class WorkloadServiceImpl implements WorkloadService {

    @Autowired
    private CourseDao courseDao;

    @Override
    public PageInfo<Course> selectAll(Integer num, Integer size) {
        PageHelper.startPage(num, size);
        List<Course> courses = courseDao.selectAll();
        PageInfo<Course> pageInfo = new PageInfo<>(courses);
        fillWorkload(courses);
        pageInfo.setList(courses);
        return pageInfo;
    }

    @Override
    public List<Course> selectAll() {
        List<Course> courses = courseDao.selectAll();
        fillWorkload(courses);
        return courses;
    }

    @Override
    public List<InstituteCount> selectByInstitute() {
        return groupByInstitute(courseDao.selectAll(), null);
    }

    @Override
    public List<InstituteCount> searchInstitute(String kw) {
        return groupByInstitute(courseDao.selectAll(), kw == null ? "" : kw);
    }

    @Override
    public List<TeacherCount> selectByTeacher() {
        return groupByTeacher(courseDao.selectAll(), null);
    }

    @Override
    public List<TeacherCount> searchTeacher(String kw) {
        return groupByTeacher(courseDao.selectAll(), kw == null ? "" : kw);
    }

    @Override
    public List<CourseCount> selectByClassType() {
        return groupByClassType(courseDao.selectAll(), null);
    }

    @Override
    public List<CourseCount> searchClassType(String kw) {
        return groupByClassType(courseDao.selectAll(), kw == null ? "" : kw);
    }

    @Override
    public boolean addCourse(Course s) {
        if (s == null || s.getSid() == null || courseDao.searchCourseBySid(s.getSid()) > 0) {
            return false;
        }
        courseDao.importCourse(s);
        return true;
    }

    @Override
    public List<Course> searchCourse(String kw) {
        String keyword = kw == null ? "" : kw;
        List<Course> result = new ArrayList<>();
        for (Course course : courseDao.selectAll()) {
            if (trimToEmpty(course.getCoursename()).contains(keyword)) {
                fillWorkload(course);
                result.add(course);
            }
        }
        return result;
    }

    // ------------------------------------------------------------------
    // 分组汇总
    // ------------------------------------------------------------------

    /**
     * 按开课学院汇总工作量。keyword 为 null 时不过滤；否则只统计名称包含关键字的学院。
     */
    private List<InstituteCount> groupByInstitute(List<Course> allCourse, String keyword) {
        Map<String, Double> sums = new LinkedHashMap<>();
        for (Course course : allCourse) {
            String institute = trimToEmpty(course.getOpencoursename());
            if (institute.isEmpty() || (keyword != null && !institute.contains(keyword))) {
                continue;
            }
            sums.merge(institute, WorkloadCalculator.workload(course), Double::sum);
        }
        List<InstituteCount> result = new ArrayList<>();
        for (Map.Entry<String, Double> entry : sums.entrySet()) {
            result.add(new InstituteCount(entry.getKey(), WorkloadCalculator.round2(entry.getValue())));
        }
        return result;
    }

    /**
     * 按授课教师汇总工作量。keyword 为 null 时不过滤；否则只统计姓名包含关键字的教师。
     */
    private List<TeacherCount> groupByTeacher(List<Course> allCourse, String keyword) {
        Map<String, Double> sums = new LinkedHashMap<>();
        for (Course course : allCourse) {
            String teacher = trimToEmpty(course.getTeachername());
            if (teacher.isEmpty() || (keyword != null && !teacher.contains(keyword))) {
                continue;
            }
            sums.merge(teacher, WorkloadCalculator.workload(course), Double::sum);
        }
        List<TeacherCount> result = new ArrayList<>();
        for (Map.Entry<String, Double> entry : sums.entrySet()) {
            result.add(new TeacherCount(entry.getKey(), WorkloadCalculator.round2(entry.getValue())));
        }
        return result;
    }

    /**
     * 按课程类型汇总工作量，以数据库中的去重课程类型为分组集合。
     * keyword 为 null 时不过滤；否则只统计类型名称包含关键字的课程类型。
     */
    private List<CourseCount> groupByClassType(List<Course> allCourse, String keyword) {
        Map<String, Double> sums = new LinkedHashMap<>();
        for (String type : courseDao.searchCourseType()) {
            if (type == null || type.trim().isEmpty()) {
                continue;
            }
            if (keyword != null && !type.contains(keyword)) {
                continue;
            }
            sums.put(type, 0.0);
        }
        for (Course course : allCourse) {
            String type = course.getCoursetype();
            if (type != null && sums.containsKey(type)) {
                sums.merge(type, WorkloadCalculator.workload(course), Double::sum);
            }
        }
        List<CourseCount> result = new ArrayList<>();
        for (Map.Entry<String, Double> entry : sums.entrySet()) {
            result.add(new CourseCount(entry.getKey(), WorkloadCalculator.round2(entry.getValue())));
        }
        return result;
    }

    // ------------------------------------------------------------------
    // 工具方法
    // ------------------------------------------------------------------

    private static void fillWorkload(List<Course> courses) {
        if (courses == null) {
            return;
        }
        for (Course course : courses) {
            fillWorkload(course);
        }
    }

    private static void fillWorkload(Course course) {
        course.setWorkload(String.format(Locale.ROOT, "%.2f", WorkloadCalculator.workload(course)));
    }

    private static String trimToEmpty(String value) {
        return value == null ? "" : value.trim();
    }
}