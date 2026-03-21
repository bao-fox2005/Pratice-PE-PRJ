<%-- 
    Document   : update
    Created on : Mar 21, 2026, 1:00:40 PM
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
        <h2>Update product form</h2>
        <form action="MainController" method="POST">

            <table border="1">
                <tr>
                    <td>ID</td>
                    <td><input type="text" name="id" value="${FASHION.id}" readonly="readonly" size="50"/></td>
                </tr>
                <tr>
                    <td>Product name</td>
                    <td><input type="text" name="name" value="${FASHION.name}" required /size="50"></td>
                </tr>
                <tr>
                    <td>Description</td>
                    <td><input type="text" name="description" value="${FASHION.description}" required size="50"/></td>
                </tr>
                <tr>
                    <td>Price</td>
                    <td><input type="text" name="price" value="${FASHION.price}" required size="50"/></td>
                </tr>
                <tr>
                    <td>Size</td>
                    <td><input type="text" name="size" value="${FASHION.size}" required size="50"/></td>
                </tr>
            </table>
            <br/>

            <input type="hidden" name="keyword" value="${param.keyword}" />

            <input type="hidden" name="action" value="SaveUpdate" />

            <input type="submit" value="Save to database" /> </form>
    </body>
</html>

