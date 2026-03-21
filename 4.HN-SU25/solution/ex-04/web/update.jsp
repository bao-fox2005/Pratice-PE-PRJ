<%-- 
    Document   : update
    Created on : Mar 21, 2026, 10:29:56 AM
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
        <h2>Update Room</h2>
        <form action="MainController" method="POST">
            <input type="hidden" name="id" value="${ROOM.id}" />
            
            Title: <input type="text" name="title" value="${ROOM.title}" required/><br/><br/>
            Price: <input type="number" name="price" value="${ROOM.price}" required/><br/><br/>
            Location: <input type="text" name="location" value="${ROOM.location}" required/><br/><br/>
            Description: <input type="text" name="description" value="${ROOM.description}" /><br/><br/>
            
            <input type="submit" value="SaveUpdate" name="action" />
        </form>
    </body>
</html>
