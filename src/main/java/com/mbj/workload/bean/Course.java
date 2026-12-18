package com.mbj.workload.bean;

import lombok.Data;

@Data
public class Course {
	private Integer sid;//主键 课程代码
	private String opencoursename;//开课单位
	private String courseid;//课程序号
	private String coursename;//课程名称
	private String coursetype;//课程类型
	private String teachername;//指导老师
	private String classname;//上课班级
	private String classpersonnumber;//选课人数
	private String worktime;//学时
	private String worktimeinfact;//实际学时
	private String concentratedordispersion;//集中或者分散
	private String insideoroutside;//校内或校外
	private String workside;//教学地点
	private String isbase;//是否为基地
	private String note;//备注
	private String workload; //工作量
}
