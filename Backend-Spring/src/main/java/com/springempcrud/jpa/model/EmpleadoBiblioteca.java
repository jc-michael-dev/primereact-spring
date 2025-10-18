package com.springempcrud.jpa.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.io.Serializable;

/*
* EmpleadoBiblioteca (
                sCuenta VARCHAR(12) NOT NULL,
                sPassword CHAR(8) NOT NULL,
                sNombreCompleto VARCHAR(100) NOT NULL,
                nTipo SMALLINT NOT NULL,
                CONSTRAINT empleadobiblioteca_pk PRIMARY KEY (sCuenta)*/
@Entity
public class EmpleadoBiblioteca implements Serializable {
    @Id
    @Column
    private String sCuenta;
    @Column
    private String sPassword;
    @Column
    private String sNombreCompleto;
    @Column
    private int nTipo;

    protected EmpleadoBiblioteca() {
    }

    public EmpleadoBiblioteca(String sCuenta, String sPassword, String sNombreCompleto, int nTipo) {
        this.sCuenta = sCuenta;
        this.sPassword = sPassword;
        this.sNombreCompleto = sNombreCompleto;
        this.nTipo = nTipo;
    }

    public String getsCuenta() {
        return sCuenta;
    }

    public void setsCuenta(String sCuenta) {
        this.sCuenta = sCuenta;
    }

    public String getsPassword() {
        return sPassword;
    }

    public void setsPassword(String sPassword) {
        this.sPassword = sPassword;
    }

    public String getsNombreCompleto() {
        return sNombreCompleto;
    }

    public void setsNombreCompleto(String sNombreCompleto) {
        this.sNombreCompleto = sNombreCompleto;
    }

    public int getnTipo() {
        return nTipo;
    }

    public void setnTipo(int nTipo) {
        this.nTipo = nTipo;
    }
}
