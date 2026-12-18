package com.mbj.workload.service;

import java.util.Date;
import java.util.List;

import com.mbj.workload.bean.Baseinfo;
import com.mbj.workload.bean.Person;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.Station;


public interface StudentService {


	void updatePwd(String name, String newpwd);

	void addStation(Station s);

	List<Station> searchStation(Date restarttime1, Date offlinetime1);

	void deleteStation(Integer sid);

	List<Station> searchAllStation();

	List<Object> selectTest(Integer id, String username);

	List<Baseinfo> searchAllBaseinfo();

	void addBaseinfo(Baseinfo s);
	
	boolean addCourse(Course s);

	void deleteBaseinfo(Integer id);

	void updateBaseinfo(Baseinfo s);

	Baseinfo selectBaseinfo(String machinecode);
	
	int updatePassword(Person p);
	
	List<Person> searchPerson1(String name,String type);
	
	List<Person> searchPerson2();
	
	void deletePerson(Integer id);

	void updatePersonInfo(Person p);

	void addPersonInfo(Person p);
	
	List<Course> viewAllCourseupdate();
	
	List<Course> searchAllCourse();

	void updateCourse(Course s);

	void deleteCourse(Integer id);
	
	List<Double> exportCalculateByXueYuan(List<Course> list);
	
	//1 电子电气工程学院   2
	List<Double> xiaowaishixi(List<Course> list);
	
	List<Double> kechengsheji(List<Course> list);
	
	List<Double> biyelunwen(List<Course> list);


	List exportByClassType(List<Course> allCourse);

	List exportByTeacher(List<Course> allCourse);

	List exportCalculateByInstitute(List<Course> allCourse);

	List exportCalculateByInstitute2(List<Course> allCourse);
}
 