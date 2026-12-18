package com.mbj.workload.service.impl;

import com.mbj.workload.bean.User;
import com.mbj.workload.dao.UserDao;
import com.mbj.workload.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public List<User> selectAll() {
        List<User> users1 = userDao.selectAllStudent();
        List<User> users2 = userDao.selectAllTeacher();
        List<User> users3 = userDao.selectAllAdmin();
        users1.addAll(users2);
        users1.addAll(users3);
        return users1;
    }

    @Override
    public int addStudent(User p) {
        return userDao.addStudent(p);
    }

    @Override
    public int addTeacher(User p) {
        return userDao.addTeacher(p);
    }

    @Override
    public int addAdmin(User p) {
        return userDao.addAdmin(p);
    }

    @Override
    public int deleteStudent(Integer sid) {
        return userDao.deleteStudent(sid);
    }

    @Override
    public int deleteTeacher(Integer sid) {
        return userDao.deleteTeacher(sid);
    }

    @Override
    public int deleteAdmin(Integer sid) {
        return userDao.deleteAdmin(sid);
    }

    @Override
    public int updateTeacher(User p) {
        return userDao.updateTeacher(p);
    }

    @Override
    public int updateAdmin(User p) {
        return userDao.updateAdmin(p);
    }

    @Override
    public int updateStudent(User p) {
        return userDao.updateStudent(p);
    }

    @Override
    public List<User> search(String kw) {
        List<User> users = userDao.searchStudent(kw);
        List<User> users1 = userDao.searchAdmin(kw);
        List<User> users2 = userDao.searchTeacher(kw);
        users.addAll(users1);
        users.addAll(users2);
        return users;
    }

    @Override
    public int selectTeacherCount() {
        return userDao.selectAllTeacher().size();
    }

    @Override
    public User selectByIdAndType(Integer id, String type) {
        if (type.equals("1")) {
            return userDao.selectStudentById(id);
        } else if (type.equals("2")) {
            return userDao.selectTeacherById(id);
        } else {
            return userDao.selectAdminById(id);
        }
    }

}
