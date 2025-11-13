
package ec.edu.istr.violentometroistr.modelo;

import java.io.Serializable;

/**
 *
 * @author jhonatan
 */
public class Situacion implements Serializable {
    
    private String descripcion;
    private NivelViolencia nivel;
    private boolean seleccionada;
    
    public Situacion() {}
    
    public Situacion(String descripcion, NivelViolencia nivel) {
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.seleccionada = false;
    }
    
    // Getters y Setters
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public NivelViolencia getNivel() {
        return nivel;
    }
    
    public void setNivel(NivelViolencia nivel) {
        this.nivel = nivel;
    }
    
    public boolean isSeleccionada() {
        return seleccionada;
    }
    
    public void setSeleccionada(boolean seleccionada) {
        this.seleccionada = seleccionada;
    }
}