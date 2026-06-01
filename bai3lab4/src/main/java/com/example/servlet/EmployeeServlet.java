package com.example.servlet;

import com.example.dao.EmployeeDao;
import com.example.model.Employee;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/employees/*")
public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao employeeDao;

    public void init() {
        employeeDao = new EmployeeDao();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        if (action == null) action = "/";

        switch (action) {
            case "/create":
                request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
                break;
            case "/edit":
                showEditForm(request, response);
                break;
            case "/view":
                viewEmployee(request, response);
                break;
            default:
                listEmployees(request, response);
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getPathInfo();

        switch (action) {
            case "/create":
                insertEmployee(request, response);
                break;
            case "/update":
                updateEmployee(request, response);
                break;
            case "/delete":
                deleteEmployee(request, response);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/employees");
                break;
        }
    }

    private void listEmployees(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Employee> list = employeeDao.selectAllEmployees();
        request.setAttribute("listEmployees", list);
        request.getRequestDispatcher("/employee-list.jsp").forward(request, response);
    }

    private void viewEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String code = request.getParameter("code");
        Employee existingEmployee = employeeDao.selectEmployee(code);
        request.setAttribute("employee", existingEmployee);
        request.getRequestDispatcher("/employee-detail.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String code = request.getParameter("code");
        Employee existingEmployee = employeeDao.selectEmployee(code);
        request.setAttribute("employee", existingEmployee);
        request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
    }

    private void insertEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String empCode = request.getParameter("empCode").trim();
        String fullName = request.getParameter("fullName").trim();
        String email = request.getParameter("email").trim();

        Map<String, String> errors = validateEmployee(empCode, fullName, email, true);

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
        } else {
            Employee newEmp = new Employee(empCode, fullName, email);
            if (employeeDao.insertEmployee(newEmp)) {
                response.sendRedirect(request.getContextPath() + "/employees");
            } else {
                errors.put("heThong", "Mã nhân viên hoặc Email đã tồn tại trong hệ thống!");
                request.setAttribute("errors", errors);
                request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
            }
        }
    }

    private void updateEmployee(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String empCode = request.getParameter("empCode").trim();
        String fullName = request.getParameter("fullName").trim();
        String email = request.getParameter("email").trim();

        // Khi update thì không cần check trùng mã empCode nữa
        Map<String, String> errors = validateEmployee(empCode, fullName, email, false);

        if (!errors.isEmpty()) {
            Employee emp = new Employee(empCode, fullName, email);
            request.setAttribute("employee", emp);
            request.setAttribute("errors", errors);
            request.getRequestDispatcher("/employee-form.jsp").forward(request, response);
        } else {
            Employee emp = new Employee(empCode, fullName, email);
            employeeDao.updateEmployee(emp);
            response.sendRedirect(request.getContextPath() + "/employees");
        }
    }

    private void deleteEmployee(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String empCode = request.getParameter("empCode");
        employeeDao.deleteEmployee(empCode);
        response.sendRedirect(request.getContextPath() + "/employees");
    }

    // SERVER-SIDE VALIDATION
    private Map<String, String> validateEmployee(String empCode, String fullName, String email, boolean checkCode) {
        Map<String, String> errors = new HashMap<>();
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";

        if (checkCode && empCode.isEmpty()) {
            errors.put("empCode", "Mã nhân viên không được để trống.");
        }
        if (fullName.isEmpty()) {
            errors.put("fullName", "Họ tên không được để trống.");
        }
        if (email.isEmpty()) {
            errors.put("email", "Email không được để trống.");
        } else if (!Pattern.compile(emailRegex).matcher(email).matches()) {
            errors.put("email", "Email không đúng định dạng.");
        }
        return errors;
    }
}