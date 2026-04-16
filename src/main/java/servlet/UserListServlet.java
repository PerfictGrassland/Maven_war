package servlet;

import service.UserService;
import entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

// Servlet 会调用 Service→DAO，查询数据库，把数据传给 JSP
// http://localhost:8082/Maven_war/user/list

// 直接访问 JSP，userList永远是 null，显示「暂无数据」
// Servlet → Service → DAO → MySQL → JSP，而直接访问 JSP，相当于跳过了所有 Java 代码，直接打开了一个空页面
// 只会让 Tomcat 渲染 JSP 页面，不会执行任何 Servlet、Service、DAO 代码
// http://localhost:8082/Maven_war/index.jsp

@WebServlet("/user/list")
public class UserListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 解决中文乱码
        resp.setContentType("text/html;charset=UTF-8");
        req.setCharacterEncoding("UTF-8");

        UserService service = new UserService();
        List<User> userList = service.getUserList();

        // 打印日志，看数据是否正常传递
        System.out.println("✅ 查到用户总数：" + userList.size());

        // 把数据放进请求域
        req.setAttribute("userList", userList);
        // 转发到 JSP 显示
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
