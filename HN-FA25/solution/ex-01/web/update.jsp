<%-- 

    Document   : update

    Created on : Mar 19, 2026, 11:07:45 PM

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

        <h1>Update University Information</h1>



        <form action="MainController" method="POST">

            ID:<input type="text" name="id" value="${uni.id}" readonly="readonly" />

            Name:<input type="text" name="name" value="${uni.name}" />

            Short Name:<input type="text" name="shortName" value="${uni.shortName}" />

            Description:<input type="text" name="description" value="${uni.description}" />

            Founded Year:<input type="number" name="foundedYear" value="${uni.foundedYear}" />

            Address:<input type="text" name="address" value="${uni.address}" />

            City:<input type="text" name="city" value="${uni.city}" />

            Region:<input type="text" name="region" value="${uni.region}" />

            Type:<input type="text" name="type" value="${uni.type}" />

            Total Students:<input type="number" name="totalStudents" value="${uni.totalStudents}" />

            Total Faculties:<input type="number" name="totalFaculties" value="${uni.totalFaculties}" />

            Is Draft:<input type="checkbox" name="isDraft" value="true" ${uni.isDraft ? 'checked' : ''} />



            <input type="hidden" name="keyword" value="${param.keyword}" />

            <input type="submit" value="Update" name="action" />

            <a href="MainController?action=Search&keyword=${param.keyword}">Cancel</a>

        </form>

    </body>

</html>