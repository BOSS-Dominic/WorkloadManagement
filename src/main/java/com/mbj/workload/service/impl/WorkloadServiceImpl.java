package com.mbj.workload.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.CourseCount;
import com.mbj.workload.bean.InstituteCount;
import com.mbj.workload.bean.TeacherCount;
import com.mbj.workload.dao.CourseDao;
import com.mbj.workload.service.WorkloadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkloadServiceImpl implements WorkloadService {

    @Autowired
    private CourseDao courseDao;

    @Override
    public PageInfo<Course> selectAll(Integer num, Integer size) {
        PageHelper.startPage(num, size);
        List<Course> courses = courseDao.selectAll();
        PageInfo<Course> coursePageInfo = new PageInfo<>(courses);
        List<Course> coursesWithWorkload = courses.stream().map(course -> {
            course.setWorkload(new DecimalFormat("#.00").format(workloadCalc(course)));
            return course;
        }).collect(Collectors.toList());
        coursePageInfo.setList(coursesWithWorkload);
        return coursePageInfo;
    }

    public List<Course> selectAll() {
        List<Course> courses = courseDao.selectAll();
        List<Course> coursesWithWorkload = courses.stream().map(course -> {
            course.setWorkload(new DecimalFormat("#.00").format(workloadCalc(course)));
            return course;
        }).collect(Collectors.toList());
        return coursesWithWorkload;
    }

    @Override
    public List<InstituteCount> selectByInstitute() {
        HashSet<String> instituteSet = new HashSet<>();
        List<Course> allCourse = courseDao.selectAll();
        //根据每个学院计算工作量
        List<InstituteCount> instituteCalculate = new ArrayList<InstituteCount>();

        if (allCourse.size() > 0) {
            for (int i = 0; i < allCourse.size(); i++) {
                instituteSet.add(allCourse.get(i).getOpencoursename().trim());
            }
        }
        if (instituteSet.size() > 0) {
            for (String t : instituteSet) {
                if (t != null && t != "") {
                    List<Course> instituteCourse = new ArrayList<Course>();
                    for (int i = 0; i < allCourse.size(); i++) {
                        if (allCourse.get(i).getOpencoursename().equals(t)) {
                            instituteCourse.add(allCourse.get(i));
                        }
                    }
                    //计算学院工作量
                    Double instituteCount = 0.0;
                    instituteCount = exportCalculateByXueYuan(instituteCourse);
                    InstituteCount i = new InstituteCount(t, (double) Math.round(instituteCount * 100) / 100);
                    instituteCalculate.add(i);
                }
            }
        }
        return instituteCalculate;
    }

    @Override
    public List<TeacherCount> selectByTeacher() {
        HashSet<String> teacherSet = new HashSet<>();
        List<Course> allCourse = courseDao.selectAll();
        //根据每个教师姓名计算工作量
        List<TeacherCount> teacherCalculate = new ArrayList<TeacherCount>();
        if (allCourse.size() > 0) {
            for (int i = 0; i < allCourse.size(); i++) {
                teacherSet.add(allCourse.get(i).getTeachername());
            }
        }
        if (teacherSet.size() > 0) {
            for (String t : teacherSet) {
                //若不为空 拿出属于教师的课程信息
                if (t != null && t != "") {

                    //所有属于这个教师的课程信息
                    List<Course> teacherCourse = new ArrayList<Course>();
                    for (int i = 0; i < allCourse.size(); i++) {
                        if (allCourse.get(i).getTeachername().equals(t)) {
                            teacherCourse.add(allCourse.get(i));
                        }
                    }
                    //计算教师工作量
                    Double teacherCount = 0.0;
                    teacherCount = exportCalculateByXueYuan(teacherCourse);
                    //将教师名称与汇总量添加到list
                    TeacherCount teachercount = new TeacherCount(t, (double) Math.round(teacherCount * 100) / 100);
                    teacherCalculate.add(teachercount);
                }
            }
        }
        return teacherCalculate;
    }

    @Override
    public List<CourseCount> selectByClassType() {
        List<Course> allCourse = courseDao.selectAll();
        List<String> courseTypeList = courseDao.searchCourseType();
        List<CourseCount> courseCalculate = new ArrayList<CourseCount>();
        for (String c : courseTypeList) {
            if (c != null && c != "") {
                //所有属于这个课程类型的课程信息
                List<Course> s = new ArrayList<Course>();
                for (int i = 0; i < allCourse.size(); i++) {
                    if (allCourse.get(i).getCoursetype().equals(c)) {
                        s.add(allCourse.get(i));
                    }
                }
                //计算改课程类型的工作量
                Double courseCount = exportCalculateByXueYuan(s);
                //将课程类型名称与汇总量添加到list
                CourseCount cCount = new CourseCount(c, (double) Math.round(courseCount * 100) / 100);
                courseCalculate.add(cCount);
            }
        }
        return courseCalculate;
    }

    @Override
    public boolean addCourse(Course s) {
        if (s.getSid() == null || courseDao.searchCourseBySid(s.getSid()) > 0)
            return false;
        courseDao.importCourse(s);
        return true;
    }

    @Override
    public List<InstituteCount> searchInstitute(String kw) {
        HashSet<String> instituteSet = new HashSet<>();
        List<Course> allCourse = courseDao.selectAll();
        //根据每个学院计算工作量
        List<InstituteCount> instituteCalculate = new ArrayList<InstituteCount>();

        if (allCourse.size() > 0) {
            for (int i = 0; i < allCourse.size(); i++) {
                if (allCourse.get(i).getOpencoursename().contains(kw)) {
                    instituteSet.add(allCourse.get(i).getOpencoursename().trim());
                }
            }
        }
        if (instituteSet.size() > 0) {
            for (String t : instituteSet) {
                if (t != null && t != "") {
                    List<Course> instituteCourse = new ArrayList<Course>();
                    for (int i = 0; i < allCourse.size(); i++) {
                        if (allCourse.get(i).getOpencoursename().equals(t)) {
                            instituteCourse.add(allCourse.get(i));
                        }
                    }
                    //计算学院工作量
                    Double instituteCount = 0.0;
                    instituteCount = exportCalculateByXueYuan(instituteCourse);
                    InstituteCount i = new InstituteCount(t, (double) Math.round(instituteCount * 100) / 100);
                    instituteCalculate.add(i);
                }
            }
        }
        return instituteCalculate;
    }

    @Override
    public List<TeacherCount> searchTeacher(String kw) {
        HashSet<String> teacherSet = new HashSet<>();
        List<Course> allCourse = courseDao.selectAll();
        //根据每个教师姓名计算工作量
        List<TeacherCount> teacherCalculate = new ArrayList<TeacherCount>();
        if (allCourse.size() > 0) {
            for (int i = 0; i < allCourse.size(); i++) {
                if (allCourse.get(i).getTeachername().contains(kw)) {
                    teacherSet.add(allCourse.get(i).getTeachername());
                }
            }
        }
        if (teacherSet.size() > 0) {
            for (String t : teacherSet) {
                //若不为空 拿出属于教师的课程信息
                if (t != null && t != "") {

                    //所有属于这个教师的课程信息
                    List<Course> teacherCourse = new ArrayList<Course>();
                    for (int i = 0; i < allCourse.size(); i++) {
                        if (allCourse.get(i).getTeachername().equals(t)) {
                            teacherCourse.add(allCourse.get(i));
                        }
                    }
                    //计算教师工作量
                    Double teacherCount = 0.0;
                    teacherCount = exportCalculateByXueYuan(teacherCourse);
                    //将教师名称与汇总量添加到list
                    TeacherCount teachercount = new TeacherCount(t, (double) Math.round(teacherCount * 100) / 100);
                    teacherCalculate.add(teachercount);
                }
            }
        }
        return teacherCalculate;
    }

    @Override
    public List<CourseCount> searchClassType(String kw) {
        List<Course> allCourse = courseDao.selectAll();
        List<String> courseTypeList = courseDao.searchCourseType();
        List<CourseCount> courseCalculate = new ArrayList<CourseCount>();
        for (String c : courseTypeList) {
            if (c != null && c != "" && c.contains(kw)) {
                //所有属于这个课程类型的课程信息
                List<Course> s = new ArrayList<Course>();
                for (int i = 0; i < allCourse.size(); i++) {
                    if (allCourse.get(i).getCoursetype().equals(c)) {
                        s.add(allCourse.get(i));
                    }
                }
                //计算改课程类型的工作量
                Double courseCount = exportCalculateByXueYuan(s);
                //将课程类型名称与汇总量添加到list
                CourseCount cCount = new CourseCount(c, (double) Math.round(courseCount * 100) / 100);
                courseCalculate.add(cCount);
            }
        }
        return courseCalculate;
    }

    @Override
    public List<Course> searchCourse(String kw) {
        List<Course> courses = courseDao.selectAll();
        List<Course> coursesWithWorkload = courses.stream()
                .filter(course -> course.getCoursename().contains(kw))
                .peek(course -> {
                    course.setWorkload(new DecimalFormat("#.00").format(workloadCalc(course)));
                }).collect(Collectors.toList());
        return coursesWithWorkload;
    }

    /**
     * 教学工作量计算
     *
     * @return
     */
    // 教师教学工作量（WL） = 教学折合学时数（JZ1） + 课程教学工作量（S）
    private Double workloadCalc(Course s) {
        Double num = Double.parseDouble(s.getClasspersonnumber());   // 选课人数
        Double credit = Double.parseDouble(s.getWorktimeinfact());   // 学分
        String courseType = s.getCoursetype();                       // 课程类型
        Double JZ1;                                                  // 教学折合学时数
        Double S;                                                    // 实践教学工作量

        // 教学折合学时数（JZ1）计算
        if (num >= 1 && num <= 40) {
            JZ1 = num * 1.0;
        } else if (num >= 41 && num <= 75) {
            JZ1 = num * 1.4;
        } else if (num >= 76 && num <= 115) {
            JZ1 = num * 1.7;
        } else if (num >= 116) {
            JZ1 = num * 1.9;
        } else {
            JZ1 = null;
        }

        // 课程教学工作量（S）的计算方法
        if (courseType.contains("实验")) {
            if (num <= 80) {
                S = Integer.parseInt(s.getWorktime()) * 0.038;
            } else {
                S = 80 * 0.038 + (Integer.parseInt(s.getWorktime()) - 80) * 0.013;
            }
        } else if (courseType.contains("课程设计")) {
            S = credit * 0.7 * num;
        } else if (courseType.contains("实习")) {
            S = credit * 0.5 * num;
        } else if (courseType.contains("综合实验")) {
            S = credit * 0.7 * num;
        } else if (courseType.contains("毕业设计") || courseType.contains("毕业论文")) {
            S = credit * 1.2 * num;
        } else {
            S = num;
        }

        if (JZ1 != null && S != null) {                              // 返回教师教学工作量
            return JZ1 + S;
        }
        return null;

    }

    private Double exportCalculateByXueYuan(List<Course> list) {
        Double count = 0.0;
        for (Course s : list) {
            count += workloadCalc(s);
        }
        return count;
    }

}
