package dao;

import entity.User;
import util.DBUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDao {
    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        // try-with-resources 自动关闭所有资源，彻底避免连接泄漏
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT id, name, age FROM user");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setAge(rs.getInt("age"));
                list.add(user);
                System.out.println("✅ 查到用户：" + user.getName() + ", 年龄：" + user.getAge());
            }
        } catch (Exception e) {
            System.out.println("❌ 查询用户失败：");
            e.printStackTrace();
        }
        return list;
    }
}