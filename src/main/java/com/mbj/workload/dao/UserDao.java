package com.mbj.workload.dao;

import com.mbj.workload.bean.Person;
import com.mbj.workload.bean.User;

import java.util.List;

public interface UserDao {

    User findStudentByUsername(String username);

    User findTeacherByUsername(String username);

    User findAdminByUsername(String username);

    List<User> selectAllStudent();

    List<User> selectAllTeacher();

    List<User> selectAllAdmin();

    int addStudent(User p);

    int addTeacher(User p);

    int addAdmin(User p);

    int deleteStudent(Integer sid);

    int deleteTeacher(Integer sid);

    int deleteAdmin(Integer sid);

    int updateStudent(User p);

    int updateTeacher(User p);

    int updateAdmin(User p);

    List<User> searchStudent(String kw);

    List<User> searchTeacher(String kw);

    List<User> searchAdmin(String kw);

    User selectStudentById(Integer id);
    User selectTeacherById(Integer id);
    User selectAdminById(Integer id);
}
