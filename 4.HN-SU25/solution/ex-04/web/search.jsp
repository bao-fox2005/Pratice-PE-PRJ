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
        <c:if test="${sessionScope.account == null}">
            <c:redirect url="login.jsp"/>
        </c:if>

        <h1>Welcome <span>${account.fullName} !</span></h1>

        <ul>
            <li> <a href="MainController?action=Logout">Logout</a><br/></li>
            <li><a href="search.jsp">Search</a></li>
        </ul>

        <form action="MainController" method="POST">
            Search by location:<input type="text" name="keyword" value="${param.keyword}" />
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
                        <th>Title</th>
                        <th>Location</th>
                        <th>Description</th>
                        <th>Posted date</th>
                        <th>Price</th>
                        <th>Tool</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${list}" var="room" varStatus="counter">

                        <tr>
                            <td>${counter.count}</td>
                            <td>${room.id}</td>
                            <td>${room.title}</td>
                            <td>${room.location}</td>
                            <td>${room.description}</td>
                            <td>${room.postedDate}</td>
                            <td>${room.price}</td>
                            <td>
                                <c:if test="${room.status != 1}">

                                    <form action="MainController" method="POST">
                                        <input type="hidden" name="id" value="${room.id}" />
                                        <input type="hidden" name="keyword" value="${param.keyword}" />
                                        <input type="submit" value="Delete" name="action" />

                                    </form>
                                </c:if>

                                <a href="MainController?action=LoadUpdate&id=${room.id}">Update</a>
                            </td>
                        </tr>

                    </c:forEach>

                </tbody>
            </table>
        </c:if>

    </body>
</html>
