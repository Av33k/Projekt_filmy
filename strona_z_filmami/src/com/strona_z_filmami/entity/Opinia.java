/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.strona_z_filmami.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author kamil
 */
@Entity
@Table(name = "opinia")
@NamedQueries({
    @NamedQuery(name = "Opinia.findAll", query = "SELECT o FROM Opinia o"),
    @NamedQuery(name = "Opinia.findById", query = "SELECT o FROM Opinia o WHERE o.id = :id"),
    @NamedQuery(name = "Opinia.findByOcena", query = "SELECT o FROM Opinia o WHERE o.ocena = :ocena"),
    @NamedQuery(name = "Opinia.findByDataDodania", query = "SELECT o FROM Opinia o WHERE o.dataDodania = :dataDodania")})
public class Opinia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "ocena")
    private int ocena;
    @Lob
    @Column(name = "komentarz")
    private String komentarz;
    @Basic(optional = false)
    @Column(name = "data_dodania")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataDodania;
    @JoinColumn(name = "film_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Film filmId;
    @JoinColumn(name = "uzytkownik_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private Uzytkownik uzytkownikId;

    public Opinia() {
    }

    public Opinia(Integer id) {
        this.id = id;
    }

    public Opinia(Integer id, int ocena, Date dataDodania) {
        this.id = id;
        this.ocena = ocena;
        this.dataDodania = dataDodania;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getOcena() {
        return ocena;
    }

    public void setOcena(int ocena) {
        this.ocena = ocena;
    }

    public String getKomentarz() {
        return komentarz;
    }

    public void setKomentarz(String komentarz) {
        this.komentarz = komentarz;
    }

    public Date getDataDodania() {
        return dataDodania;
    }

    public void setDataDodania(Date dataDodania) {
        this.dataDodania = dataDodania;
    }

    public Film getFilmId() {
        return filmId;
    }

    public void setFilmId(Film filmId) {
        this.filmId = filmId;
    }

    public Uzytkownik getUzytkownikId() {
        return uzytkownikId;
    }

    public void setUzytkownikId(Uzytkownik uzytkownikId) {
        this.uzytkownikId = uzytkownikId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Opinia)) {
            return false;
        }
        Opinia other = (Opinia) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.strona_z_filmami.entity.Opinia[ id=" + id + " ]";
    }
    
}
