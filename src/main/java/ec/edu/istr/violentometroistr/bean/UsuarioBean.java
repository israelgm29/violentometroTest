/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package ec.edu.istr.violentometroistr.bean;

import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;

/**
 *
 * @author jhonatan
 */
@Named
@SessionScoped
public class UsuarioBean implements Serializable {
    
    private Integer edad;
    private String discapacidad = "No";
    private String tipoDiscapacidad;
    private String sexo;
    private String ciudad;
    private boolean datosCompletados = false;
    
    // Constructor
    public UsuarioBean() {}
    
    // Método para guardar datos demográficos
    public String guardarDatos() {
        if (edad == null || sexo == null || ciudad == null || ciudad.isBlank()) {
            return null; // Validación básica
        }
        datosCompletados = true;
        return "violentometro?faces-redirect=true&view=ella&p=1";
    }
    
    // Getters y Setters
    public Integer getEdad() {
        return edad;
    }
    
    public void setEdad(Integer edad) {
        this.edad = edad;
    }
    
    public String getDiscapacidad() {
        return discapacidad;
    }
    
    public void setDiscapacidad(String discapacidad) {
        this.discapacidad = discapacidad;
        if (!"Sí".equals(discapacidad)) {
            this.tipoDiscapacidad = null;
        }
    }
    
    public String getTipoDiscapacidad() {
        return tipoDiscapacidad;
    }
    
    public void setTipoDiscapacidad(String tipoDiscapacidad) {
        this.tipoDiscapacidad = tipoDiscapacidad;
    }
    
    public String getSexo() {
        return sexo;
    }
    
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
    
    public String getCiudad() {
        return ciudad;
    }
    
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    
    public boolean isDatosCompletados() {
        return datosCompletados;
    }
    
    public void setDatosCompletados(boolean datosCompletados) {
        this.datosCompletados = datosCompletados;
    }
}
