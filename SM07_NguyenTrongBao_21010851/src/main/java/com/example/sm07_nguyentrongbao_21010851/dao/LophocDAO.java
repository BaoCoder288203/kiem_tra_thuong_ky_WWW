package com.example.sm07_nguyentrongbao_21010851.dao;

import com.example.sm07_nguyentrongbao_21010851.entity.Lophoc;
import java.util.List;

public interface LophocDAO {
    List<Lophoc> getAllLophoc();
    Lophoc getLophocById(String malop);
}
