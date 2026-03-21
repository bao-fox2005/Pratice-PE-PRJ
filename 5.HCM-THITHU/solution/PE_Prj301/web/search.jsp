<%-- 
    Document   : search
    Created on : Apr 26, 2025, 8:59:02 AM
    Author     : Computing Fundamental - HCM Campus
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Search Page</title>
    </head>
    <body>
        <!--your code here-->
        <c:if test="${sessionScope.user == null}">
            <c:redirect url="login.jsp"/>
        </c:if>

        <h1>Welcome to <span style="color: red">${user.fullName} !</span></h1>

        <ul>
            <li> <a href="MainController?action=Logout">Logout</a><br/></li>
            <li><a href="search.jsp">Search</a></li>
        </ul>

        <form action="MainController" method="POST">
            Search by name:<input type="text" name="keyword" value="${param.keyword}" />
            <input type="submit" value="Search" name="action"/>
        </form>

        <c:if test="${not empty NOT_FOUND}">
            <h5 style="color: red">${NOT_FOUND}</h5>
        </c:if>

        <c:if test="${not empty list}">
            <table border="1">
                <thead>
                    <tr>
                        <th>NO</th>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Description</th>
                        <th>Price</th>
                        <th>Size</th>
                        <th>Status</th>
                        <th>Tool</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${list}" var="f" varStatus="counter">

                        <tr>
                            <td>${counter.count}</td>
                            <td>${f.id}</td>
                            <td>${f.name}</td>
                            <td>${f.description}</td>
                            <td>${f.price}</td>
                            <td>${f.size}</td>
                            <td>${f.status}</td>
                            <td>
                                <a href="MainController?action=LoadUpdate&id=${f.id}&keyword=${param.keyword}">Update</a>

                                <!--                                <form action="MainController" method="POST">
                                                                    <input type="hidden" name="id" value="${f.id}" />
                                                                    <input type="hidden" name="keyword" value="${param.keyword}" />
                                                                    <input type="submit" value="LoadUpdate" name="action" />                  
                                                                </form>-->

                                <a href="MainController?action=Delete&id=${f.id}&keyword=${param.keyword}" 
                                   onclick="return confirm('Bạn có CHẮC CHẮN muốn xóa món đồ này không?');"
                                   style="color: red;">Delete</a>

                            </td>
                        </tr>

                    </c:forEach>

                </tbody>
            </table>
        </c:if>
    </body>
</html>
