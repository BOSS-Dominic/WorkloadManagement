package com.mbj.workload.bean;

import com.mbj.workload.poi.excel.annotation.ExcelField;
import com.mbj.workload.poi.excel.annotation.ExcelSheet;
import lombok.Data;

/**
 * 课程信息（字段顺序同时决定 Excel 导入/导出的列顺序，调整顺序需同步历史模板）。
 */
@Data
@ExcelSheet(name = "课程信息")
public class Course {
	@ExcelField(name = "课程代码")
	private Integer sid;//主键 课程代码
	@ExcelField(name = "开课单位")
	private String opencoursename;//开课单位
	@ExcelField(name = "课程序号")
	private String courseid;//课程序号
	@ExcelField(name = "课程名称")
	private String coursename;//课程名称
	@ExcelField(name = "课程类型")
	private String coursetype;//课程类型
	@ExcelField(name = "授课教师")
	private String teachername;//指导老师
	@ExcelField(name = "上课班级")
	private String classname;//上课班级
	@ExcelField(name = "选课人数")
	private String classpersonnumber;//选课人数
	@ExcelField(name = "学时")
	private String worktime;//学时（实习/课程设计中作为计划周数使用）
	@ExcelField(name = "学分")
	private String worktimeinfact;//学分
	@ExcelField(name = "集中或分散")
	private String concentratedordispersion;//集中或者分散
	@ExcelField(name = "校内或校外")
	private String insideoroutside;//校内或校外
	@ExcelField(name = "教学地点")
	private String workside;//教学地点
	@ExcelField(name = "是否实习基地")
	private String isbase;//是否为基地
	@ExcelField(name = "备注/时间")
	private String note;//备注
	@ExcelField(name = "工作量")
	private String workload; //工作量（计算得出，不参与导入）
}