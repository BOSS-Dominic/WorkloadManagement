package com.mbj.workload.bean;

import java.util.Date;

/** 
 *
 */
public class Station {
	private Integer sid;
	private String machinecode;
	private String city;
	private String latitude;
	private String longitude;
	private String machineuser;
	private Date offlinetime;
	private Date restarttime;
	private String outoflinedate;
	private Date updatetime;
	private String yys;
	private String telephone;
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
	public Date getOfflinetime() {
		return offlinetime;
	}
	public void setOfflinetime(Date offlinetime) {
		this.offlinetime = offlinetime;
	}
	public Date getRestarttime() {
		return restarttime;
	}
	public void setRestarttime(Date restarttime) {
		this.restarttime = restarttime;
	}
	public String getOutoflinedate() {
		return outoflinedate;
	}
	public void setOutoflinedate(String outoflinedate) {
		this.outoflinedate = outoflinedate;
	}
	public Date getUpdatetime() {
		return updatetime;
	}
	public void setUpdatetime(Date updatetime) {
		this.updatetime = updatetime;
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
		return "Station [sid=" + sid + ", machinecode=" + machinecode
				+ ", city=" + city + ", latitude=" + latitude + ", longitude="
				+ longitude + ", machineuser=" + machineuser + ", offlinetime="
				+ offlinetime + ", restarttime=" + restarttime
				+ ", outoflinedate=" + outoflinedate + ", updatetime="
				+ updatetime + ", yys=" + yys + ", telephone=" + telephone
				+ "]";
	}
	public Station() {}
	
}
 