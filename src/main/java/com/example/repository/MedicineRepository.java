package com.example.repository;

import com.example.entity.Medicine;
import java.time.LocalDate;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        try (Session session = sessionFactory.openSession()) {
            Query<Medicine> query = session.createQuery(
                    "FROM Medicine m WHERE m.expiryDate < :currentDate",
                    Medicine.class
            );
            query.setParameter("currentDate", currentDate);
            return query.getResultList();
        }
    }
}
