package com.mbj.workload.service;

import com.mbj.workload.bean.User;

import java.util.List;

public interface  UserService {
    List<User> selectAll();

    int addStudent(User p);

    int addTeacher(User p);

    int addAdmin(User p);

    int deleteStudent(Integer sid);

    int deleteTeacher(Integer sid);

    int deleteAdmin(Integer sid);

    int updateTeacher(User p);

    int updateAdmin(User p);

    int updateStudent(User p);

    List<User> search(String kw);

    int selectTeacherCount();

    User selectByIdAndType(Integer id, String type);

}
