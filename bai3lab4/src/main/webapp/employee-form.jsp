<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>${employee != null ? 'Sửa nhân viên' : 'Thêm nhân viên'}</title>
    <style>
        body { font-family: Arial, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; background-color: #f9f9f9; }
        .form-box { background: white; padding: 25px; border: 1px solid #ddd; border-radius: 5px; width: 350px; box-shadow: 0 2px 5px rgba(0,0,0,0.05); }
        h3 { text-align: center; margin-top: 0; margin-bottom: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: inline-block; width: 100px; font-size: 14px; }
        input[type="text"], input[type="email"] { width: 220px; padding: 5px; border: 1px solid #ccc; border-radius: 3px; }
        .error { color: red; font-size: 12px; display: block; margin-left: 100px; margin-top: 3px; }
        .btn-group { text-align: center; margin-top: 20px; }
        .btn-submit { background-color: #666; color: white; border: none; padding: 6px 15px; cursor: pointer; border-radius: 3px; }
        .btn-back { background-color: #f2f2f2; color: #333; text-decoration: none; padding: 6px 15px; border: 1px solid #ccc; border-radius: 3px; margin-left: 10px; font-size: 14px; }
        .sys-error { background: #f8d7da; color: #721c24; padding: 8px; border-radius: 3px; font-size: 13px; text-align: center; margin-bottom: 15px; }
    </style>
</head>
<body>

<div class="form-box">
    <h3>${employee != null ? 'Sửa nhân viên' : 'Thêm nhân viên'}</h3>
    
    <c:if test="${not empty errors.heThong}">
        <div class="sys-error">${errors.heThong}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/employees${employee != null ? '/update' : '/create'}" method="POST">
        
        <div class="form-group">
            <label>Mã nhân viên:</label>
            <input type="text" name="empCode" value="${employee.empCode}" required 
                   ${employee != null ? 'readonly style="background-color:#eee;"' : ''}>
            <c:if test="${not empty errors.empCode}">
                <span class="error">${errors.empCode}</span>
            </c:if>
        </div>

        <div class="form-group">
            <label>Họ và tên:</label>
            <input type="text" name="fullName" value="${employee.fullName}" required>
            <c:if test="${not empty errors.fullName}">
                <span class="error">${errors.fullName}</span>
            </c:if>
        </div>

        <div class="form-group">
            <label>Email:</label>
            <input type="email" name="email" value="${employee.email}" required>
            <c:if test="${not empty errors.email}">
                <span class="error">${errors.email}</span>
            </c:if>
        </div>

        <div class="btn-group">
            <button type="submit" class="btn-submit">${employee != null ? 'Lưu' : 'Thêm'}</button>
            <a href="${pageContext.request.contextPath}/employees" class="btn-back">Quay lại</a>
        </div>
    </form>
</div>

</body>
</html>