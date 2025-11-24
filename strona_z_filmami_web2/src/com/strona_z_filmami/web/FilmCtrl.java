package com.strona_z_filmami.web;

import com.strona_z_filmami.dao.FilmDAO;
import com.strona_z_filmami.entity.Film;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.util.List;

@Named
@RequestScoped
public class FilmCtrl {

    @Inject
    private FilmDAO filmDAO;

    public List<Film> getFilmList() {
        return filmDAO.getFullList();
    }
}
