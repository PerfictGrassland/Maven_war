package service;

import dao.UserDao;
import entity.User;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private final UserDao userDao = new UserDao();

    public List<User> getUserList() {
        List<User> list = userDao.findAll();
        // 如果list为null，返回空集合，避免JSP空指针
        return list != null ? list : new ArrayList<>();
    }
}