<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8" />
    <title>动态 JSP 示例</title>
</head>
<body>
<h2>James, Hello World!</h2>

<%-- 1) Java 变量计算和输出 --%>
<%
    int visitors = 100;
    visitors += 5; // 假装今天有 5 位访客来
    String mood = (visitors > 100) ? "火力全开！" : "慢慢来";
%>
<p>访客数（包含本次）：<b><%= visitors %></b>，当前状态：<b><%= mood %></b></p>

<%-- 2) 循环展示（类似 PHP 中的 for 结构） --%>
<ul>
<%
    for (int i = 1; i <= 5; i++) {
%>
    <li>这是第 <%= i %> 条动态列表项</li>
<%
    }
%>
</ul>

<%-- 3) 读取请求参数（类似 PHP 的 $_GET） --%>
<%
    String name = request.getParameter("name");
    if (name == null || name.trim().isEmpty()) {
        name = "访客";
    }
%>
<p>你传入的 name 参数：<strong><%= name %></strong></p>

<%-- 4) 当前服务器时间 --%>
<p>当前时间：<%= new java.util.Date() %></p>

<%-- 5) 表单示例（刷新后可看到参数变化） --%>
<form method="get">
    输入你的名字：<input type="text" name="name" />
    <input type="submit" value="提交" />
</form>

</body>
</html>
