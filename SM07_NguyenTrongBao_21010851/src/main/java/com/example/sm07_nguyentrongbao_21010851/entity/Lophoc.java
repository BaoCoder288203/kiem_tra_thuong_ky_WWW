package com.example.sm07_nguyentrongbao_21010851.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "LOPHOC")
public class Lophoc {
    @Id
    @Column(name = "MALOP")
    private String malop;
    
    @Column(name = "TENLOP")
    private String tenlop;
    
    @OneToMany(mappedBy = "lophoc", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Sinhvien> sinhviens;

    public Lophoc() {
    }

    public Lophoc(String malop, String tenlop) {
        this.malop = malop;
        this.tenlop = tenlop;
    }

    public String getMalop() {
        return malop;
    }

    public void setMalop(String malop) {
        this.malop = malop;
    }

    public String getTenlop() {
        return tenlop;
    }

    public void setTenlop(String tenlop) {
        this.tenlop = tenlop;
    }

    public List<Sinhvien> getSinhviens() {
        return sinhviens;
    }

    public void setSinhviens(List<Sinhvien> sinhviens) {
        this.sinhviens = sinhviens;
    }
}
