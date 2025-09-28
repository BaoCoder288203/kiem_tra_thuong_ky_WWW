package com.example.sm07_nguyentrongbao_21010851.dao;

import com.example.sm07_nguyentrongbao_21010851.entity.Sinhvien;
import java.util.List;

public interface SinhvienDAO {
    List<Sinhvien> getAllSinhvien();
    Sinhvien getSinhvienById(String masv);
    void updateSinhvien(Sinhvien sinhvien);
    List<Sinhvien> getSinhvienByClass(String malop);
}
