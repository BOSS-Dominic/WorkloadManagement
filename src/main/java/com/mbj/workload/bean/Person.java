package com.mbj.workload.bean;
/** 

 */
public class Person {
	
	private Integer id;//主键
	private String name;//姓名
	private String code;//编号
	private String type;//用户类型  1：学生  2：教师 3：管理员
	private String password;//密码
	private String isDelete;//是否有效
	private String gender;//性别
	private String text;//简介
	private String item;//所属部门
	
	
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getItem() {
		return item;
	}
	public void setItem(String item) {
		this.item = item;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getIsDelete() {
		return isDelete;
	}
	public void setIsDelete(String isDelete) {
		this.isDelete = isDelete;
	}
	@Override
	public String toString() {
		return "Person [id=" + id + ", name=" + name + ", code=" + code
				+ ", type=" + type + ", password=" + password + ", isDelete="
				+ isDelete + ", gender=" + gender + ", text=" + text
				+ ", item=" + item + "]";
	}
	
	
	

}
 