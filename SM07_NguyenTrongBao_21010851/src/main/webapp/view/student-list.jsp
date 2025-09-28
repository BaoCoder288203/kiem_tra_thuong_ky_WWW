<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách Sinh viên</title>
    <style>
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background-color: white;
            padding: 20px;
        }
        .header {
            text-align: center;
            margin-bottom: 30px;
        }
        .header h1 {
            margin: 0;
            font-size: 24px;
        }
        .header h2 {
            margin: 10px 0 0 0;
            font-size: 18px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 12px;
            text-align: left;
        }
        th {
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>SM07_NguyenTrongBao_21010851</h1>
            <h2>Danh sách Sinh Viên</h2>
        </div>

        <c:if test="${not empty error}">
            <div class="error">
                ${error}
            </div>
        </c:if>

        <c:if test="${not empty success}">
            <div class="success">
                ${success}
            </div>
        </c:if>

        <table>
            <thead>
                <tr>
                    <th>Tên Lớp</th>
                    <th>Mã SV</th>
                    <th>Tên SV</th>
                    <th>Email</th>
                    <th>Địa chỉ</th>
                    <th>Điện thoại</th>
                    <th>Thao tác</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${not empty students}">
                        <c:forEach var="student" items="${students}">
                            <tr>
                                <td>${student.lophoc.tenlop}</td>
                                <td>${student.masv}</td>
                                <td>${student.tensv}</td>
                                <td>${student.email}</td>
                                <td>${student.diachi}</td>
                                <td>${student.dienthoai}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/edit-student?masv=${student.masv}" 
                                       class="edit-link">Edit</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:when>
                    <c:otherwise>
                        <tr>
                            <td colspan="7" style="text-align: center; color: #666;">
                                Không có dữ liệu sinh viên
                            </td>
                        </tr>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>
</body>
</html>
