package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // 标准JDBC配置，无任何MySQL特有类，IDEA 100%识别
    private static final String URL = "jdbc:mysql://localhost:3306/mydb?useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    // 静态块加载驱动，捕获所有异常，彻底解决受检异常问题
    static {
        try {
            // 加载MySQL驱动（MySQL 8+ 可省略，但保留更兼容）
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            // 驱动加载失败，直接抛出运行时异常，终止启动
            throw new RuntimeException("MySQL驱动加载失败，请检查依赖", e);
        }
    }

    // 获取连接，抛出受检异常，由调用方处理
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 测试连接方法，直接运行即可验证
    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("✅ 数据库连接成功！");
        } catch (SQLException e) {
            System.out.println("❌ 数据库连接失败：");
            e.printStackTrace();
        }
    }
}