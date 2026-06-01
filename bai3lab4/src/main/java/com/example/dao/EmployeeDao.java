package com.example.dao;

import com.example.model.Employee;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDao {
    private final String jdbcURL = "jdbc:sqlserver://localhost:1433;databaseName=EmployeeDB;encrypt=true;trustServerCertificate=true";
    private final String jdbcUsername = "sa";
    private final String jdbcPassword = "123456";

    protected Connection getConnection() {
        Connection connection = null;
        try {
            // 1. Khai báo Driver của SQL Server (Thay cho driver MySQL cũ)
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // 2. Đường dẫn kết nối đến SQL Server (Hãy check kỹ tên Database, user và password của bạn nhé)
            String jdbcURL = "jdbc:sqlserver://localhost:1433;databaseName=EmployeeDB;encrypt=true;trustServerCertificate=true;";
            String jdbcUsername = "sa"; 
            String jdbcPassword = "123456"; // Điền đúng mật khẩu SQL Server máy bạn
            
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            // In ra lỗi chi tiết ở tab Console/Output của IDE để dễ theo dõi nếu vẫn lỗi
            e.printStackTrace(); 
        }
        return connection;
    }

    // 1. READ: Lấy tất cả nhân viên
    public List<Employee> selectAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                employees.add(new Employee(rs.getString("emp_code"), rs.getString("full_name"), rs.getString("email")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return employees;
    }

    // 2. READ DETAIL: Lấy chi tiết 1 nhân viên
    public Employee selectEmployee(String empCode) {
        Employee employee = null;
        String sql = "SELECT * FROM employees WHERE emp_code = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empCode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    employee = new Employee(rs.getString("emp_code"), rs.getString("full_name"), rs.getString("email"));
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return employee;
    }

    // 3. CREATE: Thêm mới nhân viên
    public boolean insertEmployee(Employee emp) {
        String sql = "INSERT INTO employees (emp_code, full_name, email) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getEmpCode());
            ps.setString(2, emp.getFullName());
            ps.setString(3, emp.getEmail());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // 4. UPDATE: Cập nhật thông tin nhân viên
    public boolean updateEmployee(Employee emp) {
        String sql = "UPDATE employees SET full_name = ?, email = ? WHERE emp_code = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getFullName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getEmpCode());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    // 5. DELETE: Xóa nhân viên
    public boolean deleteEmployee(String empCode) {
        String sql = "DELETE FROM employees WHERE emp_code = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, empCode);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}
