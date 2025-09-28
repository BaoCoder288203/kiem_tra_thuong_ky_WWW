package com.example.sm07_nguyentrongbao_21010851.dao.impl;

import com.example.sm07_nguyentrongbao_21010851.dao.LophocDAO;
import com.example.sm07_nguyentrongbao_21010851.entity.Lophoc;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class LophocDAOImpl implements LophocDAO {
    private EntityManagerFactory emf;
    private EntityManager em;

    public LophocDAOImpl() {
        emf = Persistence.createEntityManagerFactory("student-management");
        em = emf.createEntityManager();
    }

    @Override
    public List<Lophoc> getAllLophoc() {
        try {
            TypedQuery<Lophoc> query = em.createQuery(
                "SELECT l FROM Lophoc l ORDER BY l.tenlop ASC", 
                Lophoc.class
            );
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Lophoc getLophocById(String malop) {
        try {
            return em.find(Lophoc.class, malop);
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
