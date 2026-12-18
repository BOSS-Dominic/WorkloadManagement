package com.mbj.workload.service;

import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;

import javax.persistence.criteria.CriteriaBuilder;
import java.util.List;

public interface CourseService {
    List<Course> selectAll();

    PageInfo<Course> selectAll(Integer num, Integer size);

    Boolean deleteById(Integer id);

    Integer updateById(Course s);

    Boolean add(Course s);

    List<Course> search(String kw);

    int selectAllCount();

    int selectInstituteCount();

    int selectClassTypeCount();

    List<Course> selectLatest();
}
