<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chỉnh sửa thông tin Sinh viên</title>
</head>
<style>
    .container {
        max-width: 600px;
        margin: auto;
        background: white;
        padding: 20px;
        border-radius: 8px;
    }
    .header {
        text-align: center;
        margin-bottom: 20px;
    }
    .header h1 {
        margin: 0;
        font-size: 24px;
    }
    .header h2 {
        margin: 5px 0 0;
        font-size: 18px;
    }
    .form-group {
        margin-bottom: 15px;
    }
    .form-group label {
        display: block;
        margin-bottom: 5px;
    }
    .form-group input, .form-group select {
        width: 100%;
        padding: 8px;
        box-sizing: border-box;
    }
    .form-row {
        display: flex;
        justify-content: space-between;
    }
    .form-row .form-group {
        flex: 1;
        margin-right: 10px;
    }
    .form-row .form-group:last-child {
        margin-right: 0;
    }
    .button-group {
        text-align: center;
        margin-top: 20px;
    }
    .error {
        color: red;
        margin-bottom: 15px;
        text-align: center;
    }
    .success {
        color: green;
        margin-bottom: 15px;
        text-align: center;
    }
    .required {
        color: red;
    }
</style>
<body>
    <div class="container">
        <div class="header">
            <h1>SM07_NguyenTrongBao_21010851</h1>
            <h2>Chỉnh sửa thông tin Sinh viên</h2>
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

        <c:if test="${not empty student}">
            <form action="${pageContext.request.contextPath}/edit-student" method="post">
                <div class="form-row">
                    <div class="form-group">
                        <label for="masv">Mã SV <span class="required">*</span></label>
                        <input type="text" id="masv" name="masv" value="${student.masv}" readonly>
                    </div>
                    <div class="form-group">
                        <label for="tensv">Tên SV <span class="required">*</span></label>
                        <input type="text" id="tensv" name="tensv" value="${student.tensv}" required>
                    </div>
                </div>

                <div class="form-group">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" value="${student.email}">
                </div>

                <div class="form-group">
                    <label for="diachi">Địa chỉ</label>
                    <input type="text" id="diachi" name="diachi" value="${student.diachi}">
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label for="dienthoai">Điện thoại</label>
                        <input type="tel" id="dienthoai" name="dienthoai" value="${student.dienthoai}">
                    </div>
                    <div class="form-group">
                        <label for="malop">Mã Lớp <span class="required">*</span></label>
                        <select id="malop" name="malop" required>
                            <option value="">-- Chọn lớp --</option>
                            <c:forEach var="lop" items="${classes}">
                                <option value="${lop.malop}" 
                                    <c:if test="${lop.malop == student.malop}">selected</c:if>>
                                    ${lop.malop} - ${lop.tenlop}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </div>

                <div class="form-group">
                    <label for="ngaysinh">Ngày sinh</label>
                    <input type="date" id="ngaysinh" name="ngaysinh" 
                           value="<fmt:formatDate value='${student.ngaysinh}' pattern='yyyy-MM-dd' />">
                </div>

                <div class="button-group">
                    <button type="submit" class="btn btn-primary">Cập nhật</button>
                    <a href="${pageContext.request.contextPath}/student-list" class="btn btn-secondary">Quay lại</a>
                </div>
            </form>
        </c:if>

        <c:if test="${empty student}">
            <div class="error">
                Không tìm thấy thông tin sinh viên
            </div>
            <div class="button-group">
                <a href="${pageContext.request.contextPath}/student-list" class="btn btn-secondary">Quay lại</a>
            </div>
        </c:if>
    </div>
</body>
</html>
