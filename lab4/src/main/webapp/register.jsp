<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Form Đăng Ký Người Dùng</title>
    <style>
        body { 
        font-family: Arial, sans-serif; background-color: #f4f4f4; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .form-container { background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); width: 400px; }
        .form-container h2 { text-align: center; margin-bottom: 20px; color: #333; }
        .form-group { margin-bottom: 15px; }
        .form-group label { display: block; font-weight: bold; margin-bottom: 5px; color: #555; }
        .form-group input[type="text"], .form-group select { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        .radio-group { margin-top: 5px; }
        .radio-group label { display: inline; font-weight: normal; margin-right: 15px; }
        .error { color: red; font-size: 13px; margin-top: 5px; display: block; }
        .btn-submit { width: 100%; background-color: #28a745; color: white; border: none; padding: 10px; border-radius: 4px; font-size: 16px; cursor: pointer; font-weight: bold; }
        .btn-submit:hover { background-color: #218838; }
    </style>
</head>
<body>

<div class="form-container">
    <h2>Form Đăng Ký Người Dùng</h2>
    <c:if test="${not empty errors.heThong}">
        <div style="background-color: #f8d7da; color: #721c24; padding: 10px; border-radius: 4px; margin-bottom: 15px; text-align: center; font-size: 14px; border: 1px solid #f5c6cb;">
            ${errors.heThong}
        </div>
    </c:if>
    <form action="RegistrationServlet" method="POST">
        
        <div class="form-group">
            <label>Họ tên:</label>
            <input type="text" name="hoTen" value="${param.hoTen}">
            <c:if test="${not empty errors.hoTen}">
                <span class="error">${errors.hoTen}</span>
            </c:if>
        </div>

        <div class="form-group">
            <label>Email:</label>
            <input type="text" name="email" value="${param.email}">
            <c:if test="${not empty errors.email}">
                <span class="error">${errors.email}</span>
            </c:if>
        </div>

        <div class="form-group">
            <label>Tuổi:</label>
            <input type="text" name="tuoi" value="${param.tuoi}">
            <c:if test="${not empty errors.tuoi}">
                <span class="error">${errors.tuoi}</span>
            </c:if>
        </div>

        <div class="form-group">
            <label>Giới tính:</label>
            <div class="radio-group">
                <input type="radio" name="gioiTinh" id="nam" value="Nam" ${param.gioiTinh == 'Nam' ? 'checked' : ''}>
                <label for="nam">Nam</label>
                <input type="radio" name="gioiTinh" id="nu" value="Nữ" ${param.gioiTinh == 'Nữ' ? 'checked' : ''}>
                <label for="nu">Nữ</label>
            </div>
            <c:if test="${not empty errors.gioiTinh}">
                <span class="error">${errors.gioiTinh}</span>
            </c:if>
        </div>

        <div class="form-group">
            <label>Chuyên ngành:</label>
            <select name="chuyenNganh">
                <option value="">Chọn chuyên ngành</option>
                <option value="Công nghệ thông tin" ${param.chuyenNganh == 'Công nghệ thông tin' ? 'selected' : ''}>Công nghệ thông tin</option>
                <option value="Kinh doanh quốc tế" ${param.chuyenNganh == 'Kinh doanh quốc tế' ? 'selected' : ''}>Kinh doanh quốc tế</option>
                <option value="Ngôn ngữ Anh" ${param.chuyenNganh == 'Ngôn ngữ Anh' ? 'selected' : ''}>Ngôn ngữ Anh</option>
                <option value="Ngôn ngữ Nhật" ${param.chuyenNganh == 'Ngôn ngữ Nhật' ? 'selected' : ''}>Ngôn ngữ Nhật</option>
            </select>
            <c:if test="${not empty errors.chuyenNganh}">
                <span class="error">${errors.chuyenNganh}</span>
            </c:if>
        </div>

        <button type="submit" class="btn-submit">Đăng ký</button>
    </form>
</div>

</body>
</html>