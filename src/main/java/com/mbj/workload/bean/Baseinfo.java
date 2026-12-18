package com.mbj.workload.bean;



/** 
 *
 * 
 */
public class Baseinfo {
	private Integer sid;//主键
	private String machinecode;//课程序号
	private String city;//课程名称
	private String latitude;//授课老师
	private String longitude;//上课班级
	private String machineuser;//选课人数
	private String yys;//课程学时
	private String telephone;//课程学时/学时
	public Integer getSid() {
		return sid;
	}
	public void setSid(Integer sid) {
		this.sid = sid;
	}
	public String getMachinecode() {
		return machinecode;
	}
	public void setMachinecode(String machinecode) {
		this.machinecode = machinecode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getLatitude() {
		return latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	public String getLongitude() {
		return longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	public String getMachineuser() {
		return machineuser;
	}
	public void setMachineuser(String machineuser) {
		this.machineuser = machineuser;
	}
	public String getYys() {
		return yys;
	}
	public void setYys(String yys) {
		this.yys = yys;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	@Override
	public String toString() {
		return "Baseinfo [sid=" + sid + ", machinecode=" + machinecode
				+ ", city=" + city + ", latitude=" + latitude + ", longitude="
				+ longitude + ", machineuser=" + machineuser + ", yys=" + yys
				+ ", telephone=" + telephone + "]";
	}
	public Baseinfo(Integer sid, String machinecode, String city,
			String latitude, String longitude, String machineuser, String yys,
			String telephone) {
		super();
		this.sid = sid;
		this.machinecode = machinecode;
		this.city = city;
		this.latitude = latitude;
		this.longitude = longitude;
		this.machineuser = machineuser;
		this.yys = yys;
		this.telephone = telephone;
	}
	public Baseinfo() {}
	
	
	
}
 