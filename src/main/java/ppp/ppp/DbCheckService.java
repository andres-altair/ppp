package ppp.ppp;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;

@Service
public class DbCheckService {

    @PersistenceContext
    private EntityManager em;

    public boolean isDatabaseUp() {
        try {
            // Ejecuta un query simple
            em.createNativeQuery("SELECT 1").getSingleResult();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}