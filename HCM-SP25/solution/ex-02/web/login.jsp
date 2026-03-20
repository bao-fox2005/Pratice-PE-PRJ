<%-- 
    Document   : login
    Created on : Mar 11, 2022, 9:02:11 PM
    Author     : hd
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <!--your code here-->

        <form action="MainController" method="POST">
            UserID:<input type="text" name="userID" value="" required/>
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

