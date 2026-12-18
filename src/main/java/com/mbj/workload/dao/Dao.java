package com.mbj.workload.dao;

import java.util.Date;
import java.util.List;

import com.mbj.workload.bean.Baseinfo;
import com.mbj.workload.bean.Person;
import com.mbj.workload.bean.Course;
import com.mbj.workload.bean.Station;


public interface Dao {
	
	Person searchPerson(String userName);
	
	void updatePwd(String name, String newpwd);

	void addStation(Station s);

	List<Station> searchStation(Date restarttime1, Date offlinetime1);

	void deleteStation(Integer sid);

	List<Station> searchAllStation();

	List<Object> selectTest();

	List<Baseinfo> searchAllBaseinfo();

	void addBaseinfo(Baseinfo s);

	void deleteBaseinfo(Integer id);

	void updateBaseinfo(Baseinfo s);

	Baseinfo selectBaseinfo(String machinecode);
	
	int updatePassword(Person p);

	List<Person> searchPerson1(String name, String type);

	List<Person> searchPerson2();

	void deletePerson(Integer id);

	void updatePersonInfo(Person p);

	void addPersonInfo(Person p);

	void addCourse(Course s);

	void importCourse(Course s);

	List<Course> viewAllCourseupdate();

	void updateCourse(Course s);

	void deleteCourse(Integer id);

	List<Course> searchAllCourse();

	List<String> searchCourseType();

    Integer searchCourseBySid(Integer sid);

	void deletePersonPermanet(Integer id);
}
