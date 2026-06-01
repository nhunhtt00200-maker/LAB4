<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Kết Quả Đăng Ký</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f4f4f4; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .result-container { background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); width: 450px; }
        h2 { text-align: center; color: #28a745; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        table, th, td { border: 1px solid #ddd; }
        th, td { padding: 12px; text-align: left; }
        th { background-color: #f8f9fa; color: #555; }
        .back-link { display: block; text-align: center; margin-top: 20px; text-decoration: none; color: #007bff; font-weight: bold; }
        .back-link:hover { text-decoration: underline; }
    </style>
</head>
<body>

<div class="result-container">
    <h2>Đăng Ký Thành Công!</h2>
    <p style="text-align: center; color:#666;">Dưới đây là thông tin tài khoản đã ghi nhận hệ thống:</p>
    
    <table>
        <tr>
            <th>Trường thông tin</th>
            <th>Dữ liệu đã nhập</th>
        </tr>
        <tr>
            <td><strong>Họ và tên:</strong></td>
            <td>${user.hoTen}</td>
        </tr>
        <tr>
            <td><strong>Email:</strong></td>
            <td>${user.email}</td>
        </tr>
        <tr>
            <td><strong>Tuổi:</strong></td>
            <td>${user.tuoi == 0 ? 'Chưa cung cấp' : user.tuoi}</td>
        </tr>
        <tr>
            <td><strong>Giới tính:</strong></td>
            <td>${user.gioiTinh}</td>
        </tr>
        <tr>
            <td><strong>Chuyên ngành:</strong></td>
            <td>${user.chuyenNganh}</td>
        </tr>
    </table>

    <a href="register.jsp" class="back-link"> Quay lại Form Đăng Ký</a>
</div>

</body>
</html>