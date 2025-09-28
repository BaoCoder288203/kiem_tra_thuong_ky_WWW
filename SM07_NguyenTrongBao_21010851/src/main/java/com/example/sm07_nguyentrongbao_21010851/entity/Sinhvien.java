package com.example.sm07_nguyentrongbao_21010851.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "SINHVIEN")
public class Sinhvien {
    @Id
    @Column(name = "MASV")
    private String masv;
    
    @Column(name = "TENSV")
    private String tensv;
    
    @Column(name = "EMAIL")
    private String email;
    
    @Column(name = "DIACHI")
    private String diachi;
    
    @Column(name = "DIENTHOAI")
    private String dienthoai;
    
    @Column(name = "MALOP")
    private String malop;
    
    @Column(name = "NGAYSINH")
    @Temporal(TemporalType.DATE)
    private Date ngaysinh;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MALOP", insertable = false, updatable = false)
    private Lophoc lophoc;

    public Sinhvien() {
    }
    
    public Sinhvien(String masv, String tensv, String email, String diachi, String dienthoai, String malop, Date ngaysinh) {
        this.masv = masv;
        this.tensv = tensv;
        this.email = email;
        this.diachi = diachi;
        this.dienthoai = dienthoai;
        this.malop = malop;
        this.ngaysinh = ngaysinh;
    }

    public String getMasv() {
        return masv;
    }

    public void setMasv(String masv) {
        this.masv = masv;
    }

    public String getTensv() {
        return tensv;
    }

    public void setTensv(String tensv) {
        this.tensv = tensv;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMalop() {
        return malop;
    }

    public void setMalop(String malop) {
        this.malop = malop;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }

    public String getDienthoai() {
        return dienthoai;
    }

    public void setDienthoai(String dienthoai) {
        this.dienthoai = dienthoai;
    }

    public Date getNgaysinh() {
        return ngaysinh;
    }

    public void setNgaysinh(Date ngaysinh) {
        this.ngaysinh = ngaysinh;
    }

    public Lophoc getLophoc() {
        return lophoc;
    }

    public void setLophoc(Lophoc lophoc) {
        this.lophoc = lophoc;
    }
}
