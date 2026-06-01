<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
    <title>Chi tiết nhân viên</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; background-color: #f9f9f9; }
        .detail-box { background: white; padding: 25px; border-radius: 5px; width: 300px; box-shadow: 0 2px 5px rgba(0,0,0,0.05); border: 1px solid #ddd; }
        h3 { margin-top: 0; margin-bottom: 20px; }
        p { font-size: 14px; margin: 10px 0; }
        .btn-back { display: inline-block; margin-top: 15px; color: #007bff; text-decoration: none; font-size: 14px; }
        .btn-back:hover { text-decoration: underline; }
    </style>
</head>
<body>

<div class="detail-box">
    <h3>Chi tiết nhân viên</h3>
    <p><strong>Mã:</strong> ${employee.empCode}</p>
    <p><strong>Họ tên:</strong> ${employee.fullName}</p>
    <p><strong>Email:</strong> ${employee.email}</p>
    
    <a href="${pageContext.request.contextPath}/employees" class="btn-back">Quay lại</a>
</div>

</body>
</html>