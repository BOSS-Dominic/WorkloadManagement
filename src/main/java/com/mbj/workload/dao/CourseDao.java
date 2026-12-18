package com.mbj.workload.dao;

import com.mbj.workload.bean.Course;

import java.util.List;

public interface CourseDao {
    List<Course> selectAll();

    int deleteById(Integer id);

    int updateById(Course id);

    int add(Course s);

    int searchCourseId(Integer sid);

    List<String> searchCourseType();

    int searchCourseBySid(Integer sid);

    void importCourse(Course s);

    List<Course> search(String kw);

    int selectAllCount();

    int selectClassTypeCount();

    int selectInstituteCount();

    List<Course> selectLatest();
}
