package org.example.holamundo;

public class Saludo {

    private String mensaje;
    private String usuario;

    public Saludo(String mensaje, String usuario) {
        this.mensaje = mensaje;
        this.usuario = usuario;
    }
    public String getMensaje() {
        return mensaje;
    }
    public String getUsuario() {
        return usuario;
    }
}
