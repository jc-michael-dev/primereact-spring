package com.springempcrud.dto;

import java.io.Serializable;

public class EmpleadoDTO implements Serializable {
    private String sCuenta;
    private String sPassword;
    private String sNombreCompleto;
    private int nTipo;

    public EmpleadoDTO() {
    }

    public EmpleadoDTO(String sCuenta, String sPassword, String sNombreCompleto, int nTipo) {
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
