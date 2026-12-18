package com.mbj.workload.service;

import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.CourseCount;
import com.mbj.workload.bean.InstituteCount;
import com.mbj.workload.bean.TeacherCount;

import java.util.List;

public interface WorkloadService {

    PageInfo<Course> selectAll(Integer num, Integer size);

    List<InstituteCount> selectByInstitute();

    List<TeacherCount> selectByTeacher();

    List<CourseCount> selectByClassType();

    List<Course> selectAll();

    boolean addCourse(Course s);

    List<InstituteCount> searchInstitute(String kw);

    List<TeacherCount> searchTeacher(String kw);

    List<CourseCount> searchClassType(String kw);

    List<Course> searchCourse(String kw);

}
