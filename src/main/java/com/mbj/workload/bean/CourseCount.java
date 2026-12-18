package com.mbj.workload.bean;

import com.mbj.workload.poi.excel.annotation.ExcelField;
import com.mbj.workload.poi.excel.annotation.ExcelSheet;

@ExcelSheet(name = "按课程类型汇总")
public class CourseCount {
	@ExcelField(name = "课程类型")
	String courseName;
	@ExcelField(name = "工作量")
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