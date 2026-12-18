package com.mbj.workload.service.impl;

import javax.annotation.Resource;

import com.mbj.workload.bean.User;
import com.mbj.workload.dao.UserDao;
import org.springframework.stereotype.Service;

import com.mbj.workload.bean.Person;
import com.mbj.workload.service.UserLoginService;


@Service
public class LoginServiceImpl implements UserLoginService{

	@Resource
	private UserDao userDao;

	@Override
	public User searchPerson(String userName, Integer type) {
		if (type.equals(1)) {
			return userDao.findStudentByUsername(userName);
		} else if(type.equals(2)) {
			return userDao.findTeacherByUsername(userName);
		} else if(type.equals(3)) {
			return userDao.findAdminByUsername(userName);
		} else {
			return null;
		}
	}

}
 