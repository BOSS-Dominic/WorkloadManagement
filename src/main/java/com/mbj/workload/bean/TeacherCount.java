package com.mbj.workload.bean;

import com.mbj.workload.poi.excel.annotation.ExcelField;
import com.mbj.workload.poi.excel.annotation.ExcelSheet;

@ExcelSheet(name = "按教师汇总")
public class TeacherCount {
	@ExcelField(name = "教师")
	String teacherName;
	@ExcelField(name = "工作量")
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