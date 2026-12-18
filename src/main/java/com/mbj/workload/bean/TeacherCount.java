package com.mbj.workload.bean;

public class TeacherCount {
	String teacherName;
	Double work;
	public String getTeacherName() {
		return teacherName;
	}
	public void setTeacherName(String teacherName) {
		this.teacherName = teacherName;
	}
	public Double getWork() {
		return work;
	}
	public void setWork(Double work) {
		this.work = work;
	}
	@Override
	public String toString() {
		return "TeacherCount [teacherName=" + teacherName + ", work=" + work
				+ "]";
	}
	public TeacherCount(String teacherName, Double work) {
		super();
		this.teacherName = teacherName;
		this.work = work;
	}
	public TeacherCount() {}
	
	
}
