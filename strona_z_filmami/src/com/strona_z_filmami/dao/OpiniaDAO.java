package com.strona_z_filmami.dao;

import com.strona_z_filmami.entity.Opinia;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class OpiniaDAO {

    @PersistenceContext(unitName = "stronaPU")
    protected EntityManager em;

    public void create(Opinia o) {
        em.persist(o);
    }

    public Opinia merge(Opinia o) {
        return em.merge(o);
    }

    public void remove(Opinia o) {
        em.remove(em.merge(o));
    }

    public Opinia find(Object id) {
        return em.find(Opinia.class, id);
    }

    public List<Opinia> getFullList() {
        return em.createQuery("SELECT o FROM Opinia o", Opinia.class).getResultList();
    }
}
