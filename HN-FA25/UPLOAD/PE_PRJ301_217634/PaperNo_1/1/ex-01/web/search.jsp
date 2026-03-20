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
        <title>Update Page</title>
    </head>
    <body>
        <!--your code here-->

        <c:if test="${sessionScope.user == null}">
            <c:redirect url="login.jsp"/>
        </c:if>
        <form name="Search" action="MainController" method="POST">
            Search:<input type="text" name="keyword" value="${param.keyword}" />
            <input type="submit" value="Search" name="action" />
        </form>

        <c:if test="${not empty ERROR}">
            <h3 style="color: red">${ERROR}</h3>
        </c:if>

        <c:if test="${not empty SUCCESS}">
            <h3 style="color: red">${SUCCESS}</h3>
        </c:if>

        <c:if test="${not empty FAIL}">
            <h3 style="color: red">${FAIL}</h3>
        </c:if>

        <c:if test="${not empty list}">
            <table border="1">
                <thead>
                    <tr>
                        <th>NO</th>
                        <th>ID</th>
                        <th>Name + Description</th>
                        <th>ShortName</th>
                        <th>FoundedYear</th>
                        <th>TotalFaculties</th>
                        <th>City</th>
                        <th>Region</th>
                        <th>Type</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>


                    <c:forEach items="${list}" var="u" varStatus="counter">
                        <tr>
                            <td>${counter.count}</td>
                            <td>${u.id}</td>
                            <td>${u.name} - ${u.description}</td>
                            <td>${u.shortName}</td>
                            <td>${u.foundedYear}</td>
                            <td>${u.totalFaculties}</td>
                            <td>${u.city}</td>
                            <td>${u.region}</td>
                            <td>${u.type}</td>
                            <td>
                                <c:if test="${u.isDraft && sessionScope.user.roleID eq 'QL'}">
                                    <form action="MainController" method="POST">
                                        <input type="hidden" name="id" value="${u.id}" />
                                        <input type="hidden" name="keyword" value="${param.keyword}" />


                                        <input type="submit" value="Delete" name="action" />
                                    </form>

                                    <!-- Update -->
                                    <form name="Edit" action="MainController">
                                        <input type="hidden" name="id" value="${u.id}" />
                                        <input type="submit" value="Edit" name="action" />

                                    </form>
                                </c:if>


                            </td>
                        </tr>

                    </c:forEach>


                </tbody>
            </table>

        </c:if>
        <a href="add.jsp">Add</a>


    </body>
</html>
