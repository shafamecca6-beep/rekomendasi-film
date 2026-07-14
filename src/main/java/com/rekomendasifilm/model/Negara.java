package com.rekomendasifilm.model;

import jakarta.persistence.*;

@Entity
@Table(name = "negara")
public class Negara {

    @Id
    @Column(name = "id_negara")
    private Integer idNegara;

    @Column(name = "nama_negara")
    private String namaNegara;

    public Negara() {
    }

    public Integer getIdNegara() {
        return idNegara;
    }

    public void setIdNegara(Integer idNegara) {
        this.idNegara = idNegara;
    }

    public String getNamaNegara() {
        return namaNegara;
    }

    public void setNamaNegara(String namaNegara) {
        this.namaNegara = namaNegara;
    }
}