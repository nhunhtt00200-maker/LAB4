package com.example.Servlet;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.example.Validation.ValidationUtil;
import com.example.dao.UserDao;
import com.example.model.User;
import javax.servlet.*;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect("register.jsp");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String hoTen = request.getParameter("hoTen") != null ? request.getParameter("hoTen").trim() : "";
        String email = request.getParameter("email") != null ? request.getParameter("email").trim() : "";
        String tuoiStr = request.getParameter("tuoi") != null ? request.getParameter("tuoi").trim() : "";
        String gioiTinh = request.getParameter("gioiTinh");
        String chuyenNganh = request.getParameter("chuyenNganh");

        Map<String, String> errors = new HashMap<>();

        if (hoTen.isEmpty()) {
            errors.put("hoTen", "Họ tên không được để trống hoặc chỉ chứa khoảng trắng.");
        }

        if (email.isEmpty()) {
            errors.put("email", "Email không được để trống.");
        } else if (!ValidationUtil.isValidEmail(email)) {
            errors.put("email", "Email không đúng định dạng (Ví dụ: abc@domain.com).");
        }

        int tuoi = 0;
        if (!tuoiStr.isEmpty()) {
            try {
                tuoi = Integer.parseInt(tuoiStr);
                if (tuoi < 18 || tuoi > 60) {
                    errors.put("tuoi", "Tuổi phải nằm trong khoảng từ 18 đến 60.");
                }
            } catch (NumberFormatException e) {
                errors.put("tuoi", "Tuổi phải nhập vào là một số nguyên hợp lệ.");
            }
        }

        if (gioiTinh == null || gioiTinh.isEmpty()) {
            errors.put("gioiTinh", "Vui lòng chọn giới tính.");
        }

        if (chuyenNganh == null || chuyenNganh.isEmpty()) {
            errors.put("chuyenNganh", "Vui lòng chọn một chuyên ngành.");
        }

        if (!errors.isEmpty()) {

            request.setAttribute("errors", errors);
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {

            User newUser = new User();
            newUser.setHoTen(hoTen);
            newUser.setEmail(email);
            newUser.setTuoi(tuoi); 
            newUser.setGioiTinh(gioiTinh);
            newUser.setChuyenNganh(chuyenNganh);


            UserDao userDao = new UserDao();
            boolean isSaved = userDao.insertUser(newUser);

            if (isSaved) {

                request.setAttribute("user", newUser);
                request.getRequestDispatcher("result.jsp").forward(request, response);
            } else {

                errors.put("heThong", "Đã xảy ra lỗi kết nối Database hoặc Email đã tồn tại. Vui lòng thử lại!");
                request.setAttribute("errors", errors);
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
        }
    }
}