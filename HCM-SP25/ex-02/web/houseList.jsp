<%-- 
    Document   : admin
    Created on : Mar 1, 2022, 8:29:12 PM
    Author     : hd
--%>


<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>House List</title>
    </head>
    <body>

        <c:if test="${sessionScope.user == null}">
            <c:redirect url="login.jsp"/>
        </c:if>

        <h1>Welcome, <span style="color: red "> ${user.name}</span></h1>
        <a href="MainController?action=Logout">Logout</a>

        <form action="MainController" method="POST">
            Search By Name: <input type="text" name="keyword" value="${param.keyword}" />
            <input type="submit" value="Search" name="action" />
        </form>

        <h3 style="color: red">${NOT_FOUND}</h3>

        <c:if test="${not empty list}">
            <table border="1">
                <thead>
                    <tr>
                        <th>No</th>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Description</th>
                        <th>Price</th>
                        <th>Size</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="h" items="${list}" varStatus="counter">

                        <tr>
                            <td>${counter.count}</td>
                            <td>${h.id}</td>
                            <td>${h.name}</td>
                            <td>${h.description}</td>
                            <td>${h.price}</td>
                            <td>${h.size}</td>
                            <td>${h.status ? 'Active' : 'Inactive'}</td>
                            <td>
                                <c:if test="${h.status}">
                                    <form action="MainController" method="POST">
                                        <input type="hidden" name="id" value="${h.id}" />
                                        <input type="hidden" name="keyword" value="${param.keyword}" />
                                        <input type="submit" value="Delete" name="action" onclick="return confirm('Ban co chac mun delete');" />
                                    </form>
                                </c:if>
                            </td>
                        </tr> 
                    </c:forEach>

                </tbody>
            </table>


        </c:if>
    </body>
</html>
