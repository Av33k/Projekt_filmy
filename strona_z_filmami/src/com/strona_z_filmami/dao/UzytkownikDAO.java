package com.strona_z_filmami.dao;

import com.strona_z_filmami.entity.Uzytkownik;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class UzytkownikDAO {

    @PersistenceContext(unitName = "stronaPU")
    protected EntityManager em;

    public void create(Uzytkownik u) {
        em.persist(u);
    }

    public Uzytkownik merge(Uzytkownik u) {
        return em.merge(u);
    }

    public void remove(Uzytkownik u) {
        em.remove(em.merge(u));
    }

    public Uzytkownik find(Object id) {
        return em.find(Uzytkownik.class, id);
    }

    public List<Uzytkownik> getFullList() {
        return em.createQuery("SELECT u FROM Uzytkownik u", Uzytkownik.class).getResultList();
    }
}
