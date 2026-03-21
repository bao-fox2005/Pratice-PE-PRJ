<%-- 
    Document   : add
    Created on : Mar 21, 2026, 10:27:13 AM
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
        <h2>Add New Room</h2>
        <form action="MainController" method="POST">
            Title: <input type="text" name="title" required/><br/><br/>
            Price: <input type="number" name="price" required/><br/><br/>
            Location: <input type="text" name="location" required/><br/><br/>
            Description: <input type="text" name="description" /><br/><br/>
            
            <input type="submit" value="AddRoom" name="action" />
        </form>
    </body>
</html>
