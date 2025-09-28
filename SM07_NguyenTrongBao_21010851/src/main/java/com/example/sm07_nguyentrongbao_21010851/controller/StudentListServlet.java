package com.example.sm07_nguyentrongbao_21010851.controller;

import com.example.sm07_nguyentrongbao_21010851.dao.SinhvienDAO;
import com.example.sm07_nguyentrongbao_21010851.dao.impl.SinhvienDAOImpl;
import com.example.sm07_nguyentrongbao_21010851.entity.Sinhvien;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class StudentListServlet extends HttpServlet {
    private SinhvienDAO sinhvienDAO;

    @Override
    public void init() throws ServletException {
        sinhvienDAO = new SinhvienDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            String updated = request.getParameter("updated");
            if (updated != null && !updated.trim().isEmpty()) {
                request.setAttribute("success", "Cập nhật thông tin sinh viên thành công!");
            }
            
            List<Sinhvien> students = sinhvienDAO.getAllSinhvien();
            request.setAttribute("students", students);
            request.getRequestDispatcher("/view/student-list.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra khi tải danh sách sinh viên");
            request.getRequestDispatcher("/view/student-list.jsp").forward(request, response);
        }
    }

    @Override
    public void destroy() {
        if (sinhvienDAO instanceof SinhvienDAOImpl) {
            ((SinhvienDAOImpl) sinhvienDAO).close();
        }
    }
}
