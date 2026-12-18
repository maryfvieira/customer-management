package org.example.customer.web;

import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;

@Named
@ViewScoped
public class DashboardBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private int totalClientes = 125;
    private int totalUsuarios = 8;
    private String statusSistema = "Online";

    public int getTotalClientes() {
        return totalClientes;
    }

    public int getTotalUsuarios() {
        return totalUsuarios;
    }

    public String getStatusSistema() {
        return statusSistema;
    }
}
