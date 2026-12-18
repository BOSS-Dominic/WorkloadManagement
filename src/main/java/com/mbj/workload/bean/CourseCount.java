package com.mbj.workload.bean;

public class CourseCount {
	String courseName;
	Double work;
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public Double getWork() {
		return work;
	}
	public void setWork(Double work) {
		this.work = work;
	}
	@Override
	public String toString() {
		return "CourseCount [CourseName=" + courseName + ", work=" + work
				+ "]";
	}
	public CourseCount(String courseName, Double work) {
		super();
		this.courseName = courseName;
		this.work = work;
	}
	public CourseCount() {}
	
	
}
