<%-- 
    Document   : login
    Created on : Apr 26, 2025, 8:58:20 AM
    Author     : Computing Fundamental - HCM Campus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <h2>Login page</h2>
        <!--your code here-->
        <form action="MainController" method="POST">
            User Name: <input type="text" name="userID" value="" required/> 
            <br/>
            <br/>
            Password:<input type="password" name="password" value="" required/>
            <br/>
            <br/>
            <div style="color: red">${ERROR}</div>
            <br/>
            <br/>
            <input type="submit" value="Login" name="action" />
        </form>
    </body>
</html>
