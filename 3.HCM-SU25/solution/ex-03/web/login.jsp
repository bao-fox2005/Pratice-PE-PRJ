<%-- 
    Document   : login
    Created on : Mar 20, 2026, 6:26:35 PM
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
        <form name="action" action="MainController" method="POST">
        
            Username:<input type="text" name="username" value="" required/>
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
