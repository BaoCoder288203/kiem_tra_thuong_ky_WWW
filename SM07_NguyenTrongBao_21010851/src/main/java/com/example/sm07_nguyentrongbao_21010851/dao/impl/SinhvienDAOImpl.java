package com.example.sm07_nguyentrongbao_21010851.dao.impl;

import com.example.sm07_nguyentrongbao_21010851.dao.SinhvienDAO;
import com.example.sm07_nguyentrongbao_21010851.entity.Sinhvien;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class SinhvienDAOImpl implements SinhvienDAO {
    private EntityManagerFactory emf;
    private EntityManager em;

    public SinhvienDAOImpl() {
        emf = Persistence.createEntityManagerFactory("student-management");
        em = emf.createEntityManager();
    }

    @Override
    public List<Sinhvien> getAllSinhvien() {
        try {
            // Clear cache trước khi query
            em.clear();
            
            TypedQuery<Sinhvien> query = em.createQuery(
                "SELECT s FROM Sinhvien s LEFT JOIN FETCH s.lophoc l ORDER BY l.tenlop ASC", 
                Sinhvien.class
            );
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Sinhvien getSinhvienById(String masv) {
        try {
            TypedQuery<Sinhvien> query = em.createQuery(
                "SELECT s FROM Sinhvien s LEFT JOIN FETCH s.lophoc WHERE s.masv = :masv", 
                Sinhvien.class
            );
            query.setParameter("masv", masv);
            List<Sinhvien> results = query.getResultList();
            return results.isEmpty() ? null : results.get(0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public void updateSinhvien(Sinhvien sinhvien) {
        try {
            em.getTransaction().begin();
            
            Sinhvien existingSinhvien = em.find(Sinhvien.class, sinhvien.getMasv());
            if (existingSinhvien != null) {
                existingSinhvien.setTensv(sinhvien.getTensv());
                existingSinhvien.setEmail(sinhvien.getEmail());
                existingSinhvien.setDiachi(sinhvien.getDiachi());
                existingSinhvien.setDienthoai(sinhvien.getDienthoai());
                existingSinhvien.setMalop(sinhvien.getMalop());
                existingSinhvien.setNgaysinh(sinhvien.getNgaysinh());
                
                existingSinhvien.setLophoc(null);
                
                em.merge(existingSinhvien);
                
                em.flush();
                
                em.refresh(existingSinhvien);
            }
            
            em.getTransaction().commit();
            
            em.clear();
            
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
    }

    @Override
    public List<Sinhvien> getSinhvienByClass(String malop) {
        try {
            TypedQuery<Sinhvien> query = em.createQuery(
                "SELECT s FROM Sinhvien s WHERE s.malop = :malop", 
                Sinhvien.class
            );
            query.setParameter("malop", malop);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void close() {
        if (em != null) {
            em.close();
        }
        if (emf != null) {
            emf.close();
        }
    }
}
