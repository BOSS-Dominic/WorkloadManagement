package com.mbj.workload.service;

import com.mbj.workload.bean.Person;
import com.mbj.workload.bean.User;


/** 
 * 
 * @version
 * 
 */
public interface UserLoginService {

	User searchPerson(String userName, Integer type);

}
 