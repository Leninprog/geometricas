package com.figuras.geometricas.Controller;

public class ScriptRequest {
    private String nombre;
    private String codigo;
    private double[] parametros;

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public double[] getParametros() { return parametros; }
    public void setParametros(double[] parametros) { this.parametros = parametros; }

}
