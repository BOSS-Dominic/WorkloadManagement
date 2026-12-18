package com.mbj.workload.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import javax.annotation.Resource;

import com.mbj.workload.bean.*;
import org.springframework.stereotype.Service;

import com.mbj.workload.dao.Dao;
import com.mbj.workload.service.StudentService;


@Service
public class StudentServiceImpl implements StudentService {

    @Resource
    private Dao dao;

    @Override
    public void updatePwd(String name, String newpwd) {
        dao.updatePwd(name, newpwd);
    }

    @Override
    public void addStation(Station s) {
        dao.addStation(s);
    }

    @Override
    public List<Station> searchStation(Date restarttime1, Date offlinetime1) {
        // TODO Auto-generated method stub
        return dao.searchStation(restarttime1, offlinetime1);
    }

    @Override
    public void deleteStation(Integer sid) {
        dao.deleteStation(sid);

    }

    @Override
    public List<Station> searchAllStation() {
        // TODO Auto-generated method stub
        return dao.searchAllStation();
    }

    @Override
    public List<Object> selectTest(Integer id, String username) {
        return dao.selectTest();

    }

    @Override
    public List<Baseinfo> searchAllBaseinfo() {
        // TODO Auto-generated method stub
        return dao.searchAllBaseinfo();
    }

    @Override
    public void addBaseinfo(Baseinfo s) {
        // TODO Auto-generated method stub
        dao.addBaseinfo(s);

    }

    @Override
    public void deleteBaseinfo(Integer id) {
        dao.deleteBaseinfo(id);

    }

    @Override
    public void updateBaseinfo(Baseinfo s) {
        dao.updateBaseinfo(s);
    }

    @Override
    public Baseinfo selectBaseinfo(String machinecode) {
        // TODO Auto-generated method stub
        return dao.selectBaseinfo(machinecode);
    }

    public int updatePassword(Person p) {
        return dao.updatePassword(p);
    }

    @Override
    public List<Person> searchPerson1(String name, String type) {
        return dao.searchPerson1(name, type);
    }

    @Override
    public List<Person> searchPerson2() {

        return dao.searchPerson2();
    }

    @Override
    public void deletePerson(Integer id) {
        //dao.deletePerson(id);
        dao.deletePersonPermanet(id);
    }

    @Override
    public void updatePersonInfo(Person p) {
        dao.updatePersonInfo(p);

    }

    @Override
    public void addPersonInfo(Person p) {
        dao.addPersonInfo(p);

    }

    @Override
    public boolean addCourse(Course s) {
        if(s.getSid() == null || dao.searchCourseBySid(s.getSid()) > 0 )
            return false;
        dao.importCourse(s);
        return true;
    }

    @Override
    public List<Course> viewAllCourseupdate() {
        // TODO Auto-generated method stub
        return dao.viewAllCourseupdate();
    }

    @Override
    public List<Course> searchAllCourse() {
        return null;
    }

    @Override
    public void updateCourse(Course s) {
        dao.updateCourse(s);
        // TODO Auto-generated method stub

    }

    @Override
    public void deleteCourse(Integer id) {
        dao.deleteCourse(id);
        // TODO Auto-generated method stub

    }

    //课程工作量算法

    @Override
    public List<Double> exportCalculateByXueYuan(List<Course> list) {
        List<Double> xiaowaishixi = xiaowaishixi(list);
        List<Double> kechengsheji = kechengsheji(list);
        List<Double> biyelunwen = biyelunwen(list);
        List<Double> Calculate = new ArrayList<>();
        Calculate.add((xiaowaishixi.get(0) + kechengsheji.get(0) + biyelunwen.get(0)));
        Calculate.add((xiaowaishixi.get(1) + kechengsheji.get(1) + biyelunwen.get(1)));
        Calculate.add((xiaowaishixi.get(2) + kechengsheji.get(2) + biyelunwen.get(2)));
        return Calculate;
    }

    //校外集中实习 校外分散 校内
    @Override
    public List<Double> xiaowaishixi(List<Course> list) {
        //1.校外集中实习（实训）：认识实习、生产实习、毕业实习教学工作量  M2=10×W×T×G×R3
        // W：计划周数  T：校外系数  G ：基地系数 R3：分组指导系数  n:授课班级人数系数
        // list1 电子电气工程学院   list2      list3  list4 汇总
        List<Course> list1 = new ArrayList<Course>();
        List<Course> list2 = new ArrayList<Course>();
        List<Course> list3 = new ArrayList<Course>();
        List<Double> list4 = new ArrayList<Double>();
        Double xiaowaishixi1 = 0.0;
        Double xiaowaishixi2 = 0.0;
        Double xiaowaishixi3 = 0.0;


        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getOpencoursename().equals("电子电气工程学院")) {
                list1.add(list.get(i));
            } else if (list.get(i).getOpencoursename().equals("")) {
                list2.add(list.get(i));
            } else if (list.get(i).getOpencoursename().equals("")) {
                list3.add(list.get(i));
            }
        }
        //信工
        if (list1.size() > 0) {
            for (int i = 0; i < list1.size(); i++) {
                xiaowaishixi1 += xiaowaishixicaculate(list1.get(i));
            }
        }
        //军官
        if (list2.size() > 0) {
            for (int i = 0; i < list2.size(); i++) {
                xiaowaishixi2 += xiaowaishixicaculate(list2.get(i));
            }
        }
        //机械
        if (list3.size() > 0) {
            for (int i = 0; i < list3.size(); i++) {
                xiaowaishixi3 += xiaowaishixicaculate(list3.get(i));
            }
        }
        list4.add(xiaowaishixi1);
        list4.add(xiaowaishixi2);
        list4.add(xiaowaishixi3);

        return list4;


    }

    public Double exportCalculateByXueYuanNew(List<Course> list) {
        Double count = 0.0;
        for(Course s: list) {
            count += workloadCalc(s);
        }
        return count;
    }

    /**
     * 教学工作量计算
     * @return
     */
    public Double workloadCalc(Course s) {

        // 教师教学工作量（WL） = 教学折合学时数（JZ1） + 课程教学工作量（S）

        // 选课人数
        Double num = Double.parseDouble(s.getClasspersonnumber());
        // 学分？
        Double credit = Double.parseDouble(s.getWorktimeinfact());
        // 课程类型
        String courseType = s.getCoursetype();

        // 教学折合学时数
        Double JZ1;
        // 时间教学工作量
        Double S;

        // 教学折合学时数（JZ1）计算
        if(num >= 1 && num <= 40) {
            JZ1 = num * 1.0;
        } else if(num >= 41 && num <= 75) {
            JZ1 = num * 1.4;
        } else if(num >= 76 && num <=115) {
            JZ1 = num * 1.7;
        } else if(num >= 116) {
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
        } else if(courseType.contains("课程设计")) {
            S = credit * 0.7 * num;
        } else if(courseType.contains("实习")) {
            S = credit * 0.5 * num;
        } else if(courseType.contains("综合实验")) {
            S = credit * 0.7 * num;
        } else if(courseType.contains("毕业设计") || courseType.contains("毕业论文")) {
            S = credit * 1.2 * num;
        } else {
            S = num;
        }

        if (JZ1 != null && S != null) {
            // 返回教师教学工作量
            return JZ1 + S;
        }
        return null;

    }

    public Double xiaowaishixicaculate(Course s) {
        /**

         3．校外集中实习（实训）：认识实习、生产实习、毕业实习教学工作量由下式计算：
         M2=10×W×T×G×R3
         4．校外分散实习（实训）教学工作量由下式计算：
         M2=3×W×G×R3
         5．校内实习（实训）教学工作量由下式计算：
         M2=12×W×R3

         // W：计划周数  T：校外系数  G ：基地系数 R3：分组指导系数  n:授课班级人数系数

         W：计划周数

         校外集中实习（实训）周数	校外系数T=1	校外系数T=0.5
         1				n≥3			2≤n<3
         2				n≥8			6≤n<8
         3				n≥12		9≤n<12
         4				n≥16		12≤n<16

         基地系数G
         到校外课程教学基地实习，G为1.2，非实习基地，G为1

         分组指导系数R3
         学生人数（n）			 R3
         n=20	  			 0.9
         n>20且每增加10人		+0.1，1.2封顶
         n<20				0.9n/20
         */
        Integer w = Integer.parseInt(s.getWorktimeinfact());
        Integer n = Integer.parseInt(s.getClasspersonnumber());
        Double t = 0.0;
        if (w == 1 && (n >= 3)) {
            t = 1.0;
        } else if (w == 1 && (n >= 2) && (n <= 3)) {
            t = 0.5;
        }
        if (w == 2 && (n >= 8)) {
            t = 1.0;
        } else if (w == 2 && (n >= 6) && (n <= 8)) {
            t = 0.5;
        }
        if (w == 3 && (n >= 12)) {
            t = 1.0;
        } else if (w == 3 && (n >= 9) && (n <= 12)) {
            t = 0.5;
        }
        if (w == 4 && (n >= 12)) {
            t = 1.0;
        } else if (w == 4 && (n >= 12) && (n <= 16)) {
            t = 0.5;
        }
        Double g = 0.0;
        if (s.getIsbase().equals("是")) {
            g = 1.2;
        } else if (s.getIsbase().equals("否")) {
            g = 1.0;
        }
        Double r3 = 0.0;
        Double xiaowaishixi = 0.0;
			
			/*
			 学生人数（n）			 R3
		n=20	  			 0.9
		n>20且每增加10人		+0.1，1.2封顶
		n<20				0.9n/20
			 
			 */

        if (n == 20) {
            r3 = 0.9;
        } else if (n > 20) {
            Double temp = (double) ((n - 20) / 10) / 10;
            r3 = 0.9 + temp;
            if (r3 >= 1.2) {
                r3 = 1.2;
            }
        } else if (n < 20) {
            r3 = (double) (0.9 * n) / 20;
        }

        if (w != null && g != null && n != null && r3 != null) {
            if (s.getInsideoroutside().equals("校外") && s.getConcentratedordispersion().equals("集中")) {
                //	校外集中 M2=10×W×T×G×R3
                xiaowaishixi = 10 * w * g * n * r3;
            } else if (s.getInsideoroutside().equals("校外") && s.getConcentratedordispersion().equals("分散")) {
                //4．校外分散实习（实训）教学工作量由下式计算：M2=3×W×G×R3
                xiaowaishixi = 3 * w * g * r3;
            } else if (s.getInsideoroutside().equals("校内")) {
                //校内  M2=12×W×R3
                xiaowaishixi = 12 * w * r3;
            }
        }

        return xiaowaishixi;
    }

    @Override
    //分别计算三个学院的课程设计工作量
    public List<Double> kechengsheji(List<Course> list) {
        List<Course> list1 = new ArrayList<Course>();
        List<Course> list2 = new ArrayList<Course>();
        List<Course> list3 = new ArrayList<Course>();
        List<Double> list4 = new ArrayList<Double>();
        Double kechengsheji1 = 0.0;
        Double kechengsheji2 = 0.0;
        Double kechengsheji3 = 0.0;


        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getOpencoursename().equals("电子电气工程学院")) {
                list1.add(list.get(i));
            } else if (list.get(i).getOpencoursename().equals("")) {
                list2.add(list.get(i));
            } else if (list.get(i).getOpencoursename().equals("")) {
                list3.add(list.get(i));
            }
        }
        //信工
        if (list1.size() > 0) {
            for (int i = 0; i < list1.size(); i++) {
                kechengsheji1 += kechengshejicaculate(list1.get(i));
            }
        }
        //军官
        if (list2.size() > 0) {
            for (int i = 0; i < list2.size(); i++) {
                kechengsheji2 += kechengshejicaculate(list2.get(i));
            }
        }
        //机械
        if (list3.size() > 0) {
            for (int i = 0; i < list3.size(); i++) {
                kechengsheji3 += kechengshejicaculate(list3.get(i));
            }
        }
        list4.add(kechengsheji1);
        list4.add(kechengsheji2);
        list4.add(kechengsheji3);

        return list4;

    }

    //课程设计工作量算法
    public Double kechengshejicaculate(Course s) {
        /**

         M2=8×W×R4
         W为计划周数，R4为指导系数，指导20个学生R4为0.9，每增加5人，R4增加0.1，每减少5人，R4减少0.1，R4最高为1.6。

         */

        Integer w = Integer.parseInt(s.getWorktime());//计划周数
        Integer n = Integer.parseInt(s.getClasspersonnumber());//选课人数
        Double R4 = 0.0;
        Double kechengsheji = 0.0;
        if (n != null) {
            if (n > 20) {
                Double temp = 0.0;
                temp = ((n.doubleValue() - 20) / 5) * 0.1;
                R4 = 0.9 + temp;
                //r4最高为1.6
                if (R4 >= 1.6) {
                    R4 = 1.6;
                }
            } else if (n <= 20) {
                if (n < 5 && n >= 0) {
                    R4 = 0.5;
                } else if (n >= 5 && n < 10) {
                    R4 = 0.6;
                } else if (n >= 10 && n < 15) {
                    R4 = 0.7;
                } else if (n >= 15 && n < 20) {
                    R4 = 0.8;
                } else if (n == 20) {
                    R4 = 0.9;
                }
            }
        }

        if (w != null && R4 != null) {
            if (s.getCoursetype().equals("课程设计")) {
                //	 课程设计 M2=8×W×R4
                kechengsheji = 8 * w * R4;
            }
        }

        return kechengsheji;
    }

    @Override
    //分别计算三个学院的毕业论文&毕业设计工作量
    public List<Double> biyelunwen(List<Course> list) {
        List<Course> list1 = new ArrayList<Course>();
        List<Course> list2 = new ArrayList<Course>();
        List<Course> list3 = new ArrayList<Course>();
        List<Double> list4 = new ArrayList<Double>();
        Double kechengsheji1 = 0.0;
        Double kechengsheji2 = 0.0;
        Double kechengsheji3 = 0.0;


        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getOpencoursename().equals("电子电气工程学院")) {
                list1.add(list.get(i));
            } else if (list.get(i).getOpencoursename().equals("")) {
                list2.add(list.get(i));
            } else if (list.get(i).getOpencoursename().equals("")) {
                list3.add(list.get(i));
            }
        }
        //信工
        if (list1.size() > 0) {
            for (int i = 0; i < list1.size(); i++) {
                kechengsheji1 += biyelunwencaculate(list1.get(i));
            }
        }
        //军官
        if (list2.size() > 0) {
            for (int i = 0; i < list2.size(); i++) {
                kechengsheji2 += biyelunwencaculate(list2.get(i));
            }
        }
        //机械
        if (list3.size() > 0) {
            for (int i = 0; i < list3.size(); i++) {
                kechengsheji3 += biyelunwencaculate(list3.get(i));
            }
        }
        list4.add(kechengsheji1);
        list4.add(kechengsheji2);
        list4.add(kechengsheji3);

        return list4;
    }

    @Override
    public List exportByClassType(List<Course> allCourse) {
        List<String> courseTypeList = dao.searchCourseType();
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
                //计算该课程类型的工作量
                Double courseCount = exportCalculateByXueYuanNew(s);
                //将课程类型名称与汇总量添加到list
                CourseCount cCount = new CourseCount(c, courseCount);
                courseCalculate.add(cCount);
            }
        }
        return courseCalculate;
    }

    @Override
    public List exportByTeacher(List<Course> allCourse) {
        HashSet<String> teacherSet = new HashSet<>();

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
                    teacherCount = exportCalculateByXueYuanNew(teacherCourse);
                    //将教师名称与汇总量添加到list
                    TeacherCount teachercount = new TeacherCount(t, teacherCount);
                    teacherCalculate.add(teachercount);
                }
            }
        }
        return teacherCalculate;
    }

    // new
    public List exportCalculateByInstitute2(List<Course> allCourse) {
        HashSet<String> instituteSet = new HashSet<>();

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
                    instituteCount = exportCalculateByXueYuanNew(instituteCourse);
                    InstituteCount i = new InstituteCount(t, instituteCount);
                    instituteCalculate.add(i);
                }
            }
        }
        return instituteCalculate;
    }

    @Override
    public List exportCalculateByInstitute(List<Course> allCourse) {
        List<Double> list = exportCalculateByXueYuan(allCourse);
        List<InstituteCount> listExprot = new ArrayList<InstituteCount>();
        InstituteCount t1 = new InstituteCount("电子电气工程学院", list.get(0));
        InstituteCount t2 = new InstituteCount("", list.get(1));
        InstituteCount t3 = new InstituteCount("", list.get(2));
        listExprot.add(t1);
        listExprot.add(t2);
        listExprot.add(t3);
        return listExprot;
    }

    //课程设计工作量算法
    public Double biyelunwencaculate(Course s) {
        /**
         j忽略不计
         M2= R5×n×（1+J）
         式中， R5为指导系数， n为学生人数。
         层次	类别		R5
         本科	毕业设计	15
         毕业论文	12
         专科	毕业设计	6
         毕业论文	5

         */

        String classname = s.getClassname();// 上课班级 判断本科专科
        String coursetype = s.getCoursetype();   //毕业论文 或 毕业设计
        Integer n = Integer.parseInt(s.getClasspersonnumber());//选课人数
        Double R5 = 0.0;
        Double biyelunwen = 0.0;
        if (n != null && classname != null && coursetype != null) {
            if (classname.contains("(专)")) {
                //毕业论文
                if (coursetype.equals("毕业论文")) {
                    R5 = 5.0;
                } else if (coursetype.equals("毕业设计")) {
                    R5 = 6.0;
                }
            } else {
                // 本科
                if (coursetype.equals("毕业论文")) {
                    R5 = 12.0;
                } else if (coursetype.equals("毕业设计")) {
                    R5 = 15.0;
                }
            }

            biyelunwen = R5 * n;
        }
        return biyelunwen;
    }

}	
 