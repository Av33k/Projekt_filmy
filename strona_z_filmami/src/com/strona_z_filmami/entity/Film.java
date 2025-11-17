/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.strona_z_filmami.entity;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.Lob;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author kamil
 */
@Entity
@Table(name = "film")
@NamedQueries({
    @NamedQuery(name = "Film.findAll", query = "SELECT f FROM Film f"),
    @NamedQuery(name = "Film.findById", query = "SELECT f FROM Film f WHERE f.id = :id"),
    @NamedQuery(name = "Film.findByTytul", query = "SELECT f FROM Film f WHERE f.tytul = :tytul"),
    @NamedQuery(name = "Film.findByRokWydania", query = "SELECT f FROM Film f WHERE f.rokWydania = :rokWydania")})
public class Film implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "tytul")
    private String tytul;
    @Column(name = "rok_wydania")
    private Integer rokWydania;
    @Lob
    @Column(name = "opis")
    private String opis;
    @JoinTable(name = "film_rezyser", joinColumns = {
        @JoinColumn(name = "film_id", referencedColumnName = "id")}, inverseJoinColumns = {
        @JoinColumn(name = "rezyser_id", referencedColumnName = "id")})
    @ManyToMany
    private Collection<Rezyser> rezyserCollection;
    @JoinTable(name = "film_aktor", joinColumns = {
        @JoinColumn(name = "film_id", referencedColumnName = "id")}, inverseJoinColumns = {
        @JoinColumn(name = "aktor_id", referencedColumnName = "id")})
    @ManyToMany
    private Collection<Aktor> aktorCollection;
    @JoinTable(name = "film_gatunek", joinColumns = {
        @JoinColumn(name = "film_id", referencedColumnName = "id")}, inverseJoinColumns = {
        @JoinColumn(name = "gatunek_id", referencedColumnName = "id")})
    @ManyToMany
    private Collection<Gatunek> gatunekCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "filmId")
    private Collection<Opinia> opiniaCollection;

    public Film() {
    }

    public Film(Integer id) {
        this.id = id;
    }

    public Film(Integer id, String tytul) {
        this.id = id;
        this.tytul = tytul;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTytul() {
        return tytul;
    }

    public void setTytul(String tytul) {
        this.tytul = tytul;
    }

    public Integer getRokWydania() {
        return rokWydania;
    }

    public void setRokWydania(Integer rokWydania) {
        this.rokWydania = rokWydania;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Collection<Rezyser> getRezyserCollection() {
        return rezyserCollection;
    }

    public void setRezyserCollection(Collection<Rezyser> rezyserCollection) {
        this.rezyserCollection = rezyserCollection;
    }

    public Collection<Aktor> getAktorCollection() {
        return aktorCollection;
    }

    public void setAktorCollection(Collection<Aktor> aktorCollection) {
        this.aktorCollection = aktorCollection;
    }

    public Collection<Gatunek> getGatunekCollection() {
        return gatunekCollection;
    }

    public void setGatunekCollection(Collection<Gatunek> gatunekCollection) {
        this.gatunekCollection = gatunekCollection;
    }

    public Collection<Opinia> getOpiniaCollection() {
        return opiniaCollection;
    }

    public void setOpiniaCollection(Collection<Opinia> opiniaCollection) {
        this.opiniaCollection = opiniaCollection;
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
        if (!(object instanceof Film)) {
            return false;
        }
        Film other = (Film) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.strona_z_filmami.entity.Film[ id=" + id + " ]";
    }
    
}
