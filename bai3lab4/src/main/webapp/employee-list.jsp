<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Danh sách nhân viên</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; background-color: #f9f9f9; }
        .container { max-width: 900px; margin: auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        h2 { text-align: center; color: #333; }
        .top-bar { display: flex; justify-content: space-between; margin-bottom: 20px; align-items: center; }
        .search-box input { padding: 6px; width: 200px; }
        .search-box button { padding: 6px 12px; cursor: pointer; }
        .btn-add { text-decoration: none; color: #007bff; font-weight: bold; }
        table { width: 100%; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #f2f2f2; }
        .action-links a { text-decoration: none; color: #007bff; margin-right: 5px; }
        .btn-delete { background: #dc3545; color: white; border: none; padding: 4px 8px; border-radius: 3px; cursor: pointer; }
        .btn-delete:hover { background: #c82333; }
        form { display: inline; }
    </style>
</head>
<body>
<div class="container">
    <h2>Danh sách nhân viên</h2>
    
    <div class="top-bar">
        <div class="search-box">
            <input type="text" placeholder="Tìm theo mã hoặc tên">
            <button>Tìm</button>
        </div>
        <a href="${pageContext.request.contextPath}/employees/create" class="btn-add">Thêm mới</a>
    </div>

    <table>
        <thead>
            <tr>
                <th>Code</th>
                <th>Họ tên</th>
                <th>Email</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="emp" items="${listEmployees}">
                <tr>
                    <td><c:out value="${emp.empCode}"/></td>
                    <td><c:out value="${emp.fullName}"/></td>
                    <td><c:out value="${emp.email}"/></td>
                    <td class="action-links">
                        <a href="${pageContext.request.contextPath}/employees/view?code=${emp.empCode}">View</a> | 
                        <a href="${pageContext.request.contextPath}/employees/edit?code=${emp.empCode}">Edit</a> | 
                        
                        <form action="${pageContext.request.contextPath}/employees/delete" method="POST" onsubmit="return confirm('Bạn có chắc chắn muốn xóa nhân viên này không?');">
                            <input type="hidden" name="empCode" value="${emp.empCode}">
                            <button type="submit" class="btn-delete">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>