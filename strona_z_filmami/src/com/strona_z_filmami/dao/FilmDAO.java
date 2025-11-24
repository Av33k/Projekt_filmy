package com.strona_z_filmami.dao;

import com.strona_z_filmami.entity.Film;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class FilmDAO {

    @PersistenceContext(unitName = "stronaPU")
    protected EntityManager em;

    public void create(Film film) {
        em.persist(film);
    }

    public Film merge(Film film) {
        return em.merge(film);
    }

    public void remove(Film film) {
        em.remove(em.merge(film));
    }

    public Film find(Object id) {
        return em.find(Film.class, id);
    }

    public List<Film> getFullList() {
        return em.createQuery("SELECT f FROM Film f", Film.class).getResultList();
    }
}
