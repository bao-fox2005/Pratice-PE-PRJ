<%-- 
    Document   : createUser
    Created on : Mar 20, 2026, 6:51:19 PM
    Author     : se193234_TranGiaBao
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Create New Account</h1>

        <%-- Chỗ này để in chữ màu đỏ "Username is duplicated!" --%>
        <h3 style="color: red">${ERROR}</h3>

        <form action="MainController" method="POST">
            Username: <input type="text" name="txtUsername" required/> <br/><br/>
            Password: <input type="password" name="txtPassword" required/> <br/><br/>
            Full Name: <input type="text" name="txtFullName" required/> <br/><br/>

            <%-- 2 trường này trong DB không có chữ NOT NULL nên bỏ chữ required đi --%>
            Phone: <input type="text" name="txtPhone" /> <br/><br/>
            Email: <input type="email" name="txtEmail" /> <br/><br/>

            <%-- Cái nút này sẽ gửi action=Create lên MainController --%>
            <input type="submit" value="Create" name="action" />

            <br/><br/>
            <a href="welcome.jsp">Back to Welcome</a>
        </form>
    </body>
</html>
