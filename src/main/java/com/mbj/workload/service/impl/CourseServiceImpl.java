package com.mbj.workload.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;
import com.mbj.workload.dao.CourseDao;
import com.mbj.workload.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseDao courseDao;

    @Override
    public List<Course> selectAll() {
        List<Course> courses = courseDao.selectAll();
        return courses;
    }

    @Override
    public PageInfo<Course> selectAll(Integer num, Integer size) {
        PageHelper.startPage(num, size);
        List<Course> courses = courseDao.selectAll();
        PageInfo<Course> pageInfo = new PageInfo<>(courses);
        return pageInfo;
    }

    @Override
    public Boolean deleteById(Integer id) {
        return courseDao.deleteById(id) == 1 ? true : false;
    }

    @Override
    public Integer updateById(Course s) {
        return courseDao.updateById(s);
    }

    @Override
    public Boolean add(Course s) {
        if(s.getSid() == null || courseDao.searchCourseId(s.getSid()) > 0 )
            return false;
        if(courseDao.add(s) > 0) {
            return true;
        }
        return false;
    }

    @Override
    public List<Course> search(String kw) {
        return courseDao.search(kw);
    }

    @Override
    public int selectAllCount() {
        return courseDao.selectAllCount();
    }

    @Override
    public int selectInstituteCount() {
        return courseDao.selectInstituteCount();
    }

    @Override
    public int selectClassTypeCount() {
        return courseDao.selectClassTypeCount();
    }

    @Override
    public List<Course> selectLatest() {
        return courseDao.selectLatest();
    }
}
