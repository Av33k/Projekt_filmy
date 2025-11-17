/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.strona_z_filmami.entity;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author kamil
 */
@Entity
@Table(name = "rezyser")
@NamedQueries({
    @NamedQuery(name = "Rezyser.findAll", query = "SELECT r FROM Rezyser r"),
    @NamedQuery(name = "Rezyser.findById", query = "SELECT r FROM Rezyser r WHERE r.id = :id"),
    @NamedQuery(name = "Rezyser.findByImie", query = "SELECT r FROM Rezyser r WHERE r.imie = :imie"),
    @NamedQuery(name = "Rezyser.findByNazwisko", query = "SELECT r FROM Rezyser r WHERE r.nazwisko = :nazwisko")})
public class Rezyser implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "imie")
    private String imie;
    @Basic(optional = false)
    @Column(name = "nazwisko")
    private String nazwisko;
    @ManyToMany(mappedBy = "rezyserCollection")
    private Collection<Film> filmCollection;

    public Rezyser() {
    }

    public Rezyser(Integer id) {
        this.id = id;
    }

    public Rezyser(Integer id, String imie, String nazwisko) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public Collection<Film> getFilmCollection() {
        return filmCollection;
    }

    public void setFilmCollection(Collection<Film> filmCollection) {
        this.filmCollection = filmCollection;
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
        if (!(object instanceof Rezyser)) {
            return false;
        }
        Rezyser other = (Rezyser) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.strona_z_filmami.entity.Rezyser[ id=" + id + " ]";
    }
    
}
