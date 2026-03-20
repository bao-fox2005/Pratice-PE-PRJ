<%-- 

    Document   : add.jsp

    Created on : Mar 19, 2026, 10:49:21 PM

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

        <h1>Add New University</h1>



        <%-- Nếu có lỗi trùng ID thì báo ở đây --%>

        <h3 style="color: red">${ERROR}</h3>



        <form action="MainController" method="POST">

            <%-- Ô ID cực quan trọng, bắt buộc nhập --%>

            ID (*): <input type="text" name="id" required /> <br/><br/>



            Name: <input type="text" name="name" required /> <br/><br/>

            Short Name: <input type="text" name="shortName"  required/> <br/><br/>

            Description: <input type="text" name="description"  required/> <br/><br/>  

            Founded Year: <input type="number" name="foundedYear"  required/> <br/><br/>

            Address: <input type="text" name="address"  required/> <br/><br/>

            City: <input type="text" name="city"  required/> <br/><br/>

            Region: <input type="text" name="region"  required/> <br/><br/>

            Type: <input type="text" name="type"  required/> <br/><br/>



            Total Faculties: <input type="number" name="totalFaculties"  required/> <br/><br/>

            Total Students: <input type="number" name="totalStudents"  required/> <br/><br/>

            Is Draft: <input type="checkbox" name="isDraft" value="true" /> <br/><br/>



            <%-- Nút bấm Create gửi về MainController --%>

            <input type="submit" name="action" value="Create" />



            <%-- Nút Hủy (quay lại trang Search) --%>

            <a href="MainController?action=Search&keyword=${param.keyword}">Cancel</a>

        </form>

    </body>

</html>