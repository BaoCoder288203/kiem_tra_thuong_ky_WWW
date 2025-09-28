package com.example.sm07_nguyentrongbao_21010851.controller;

import com.example.sm07_nguyentrongbao_21010851.dao.LophocDAO;
import com.example.sm07_nguyentrongbao_21010851.dao.SinhvienDAO;
import com.example.sm07_nguyentrongbao_21010851.dao.impl.LophocDAOImpl;
import com.example.sm07_nguyentrongbao_21010851.dao.impl.SinhvienDAOImpl;
import com.example.sm07_nguyentrongbao_21010851.entity.Lophoc;
import com.example.sm07_nguyentrongbao_21010851.entity.Sinhvien;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class EditStudentServlet extends HttpServlet {
    private SinhvienDAO sinhvienDAO;
    private LophocDAO lophocDAO;

    @Override
    public void init() throws ServletException {
        sinhvienDAO = new SinhvienDAOImpl();
        lophocDAO = new LophocDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String masv = request.getParameter("masv");
        
        if (masv != null && !masv.trim().isEmpty()) {
            try {
                Sinhvien student = sinhvienDAO.getSinhvienById(masv);
                List<Lophoc> classes = lophocDAO.getAllLophoc();
                
                if (student != null) {
                    request.setAttribute("student", student);
                    request.setAttribute("classes", classes);
                    request.getRequestDispatcher("/view/edit-student.jsp").forward(request, response);
                } else {
                    request.setAttribute("error", "Không tìm thấy sinh viên với mã: " + masv);
                    response.sendRedirect(request.getContextPath() + "/student-list");
                }
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Có lỗi xảy ra khi tải thông tin sinh viên");
                response.sendRedirect(request.getContextPath() + "/student-list");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/student-list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            String masv = request.getParameter("masv");
            String tensv = request.getParameter("tensv");
            String email = request.getParameter("email");
            String diachi = request.getParameter("diachi");
            String dienthoai = request.getParameter("dienthoai");
            String malop = request.getParameter("malop");
            String ngaysinhStr = request.getParameter("ngaysinh");

            if (masv == null || masv.trim().isEmpty() ||
                tensv == null || tensv.trim().isEmpty() ||
                malop == null || malop.trim().isEmpty()) {
                request.setAttribute("error", "Mã sinh viên, tên sinh viên và mã lớp là bắt buộc");
                doGet(request, response);
                return;
            }

            Sinhvien student = sinhvienDAO.getSinhvienById(masv);
            if (student == null) {
                request.setAttribute("error", "Không tìm thấy sinh viên với mã: " + masv);
                doGet(request, response);
                return;
            }

            student.setTensv(tensv);
            student.setEmail(email);
            student.setDiachi(diachi);
            student.setDienthoai(dienthoai);
            student.setMalop(malop);

            if (ngaysinhStr != null && !ngaysinhStr.trim().isEmpty()) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date ngaysinh = sdf.parse(ngaysinhStr);
                    student.setNgaysinh(ngaysinh);
                } catch (ParseException e) {
                    request.setAttribute("error", "Định dạng ngày sinh không hợp lệ");
                    doGet(request, response);
                    return;
                }
            }

            sinhvienDAO.updateSinhvien(student);
            
            String redirectUrl = request.getContextPath() + "/student-list?updated=" + System.currentTimeMillis();
            response.sendRedirect(redirectUrl);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra khi cập nhật thông tin sinh viên");
            doGet(request, response);
        }
    }

    @Override
    public void destroy() {
        if (sinhvienDAO instanceof SinhvienDAOImpl) {
            ((SinhvienDAOImpl) sinhvienDAO).close();
        }
        if (lophocDAO instanceof LophocDAOImpl) {
            ((LophocDAOImpl) lophocDAO).close();
        }
    }
}
