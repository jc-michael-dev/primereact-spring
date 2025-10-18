package com.springempcrud.fbo;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;

public class EmpleadoForm {
    @NotNull
    private String sCuenta;
    @NotNull
    private String sPassword;
    @NotNull
    private String sNombreCompleto;

    private int nTipo;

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
