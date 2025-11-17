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
@Table(name = "gatunek")
@NamedQueries({
    @NamedQuery(name = "Gatunek.findAll", query = "SELECT g FROM Gatunek g"),
    @NamedQuery(name = "Gatunek.findById", query = "SELECT g FROM Gatunek g WHERE g.id = :id"),
    @NamedQuery(name = "Gatunek.findByNazwa", query = "SELECT g FROM Gatunek g WHERE g.nazwa = :nazwa")})
public class Gatunek implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "nazwa")
    private String nazwa;
    @ManyToMany(mappedBy = "gatunekCollection")
    private Collection<Film> filmCollection;

    public Gatunek() {
    }

    public Gatunek(Integer id) {
        this.id = id;
    }

    public Gatunek(Integer id, String nazwa) {
        this.id = id;
        this.nazwa = nazwa;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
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
        if (!(object instanceof Gatunek)) {
            return false;
        }
        Gatunek other = (Gatunek) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.strona_z_filmami.entity.Gatunek[ id=" + id + " ]";
    }
    
}
