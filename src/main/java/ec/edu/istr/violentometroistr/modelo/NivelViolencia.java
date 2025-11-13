/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package ec.edu.istr.violentometroistr.modelo;

/**
 *
 * @author jhonatan
 */
public enum NivelViolencia {
    ALERTA("Alerta", "#90EE90", 1),
    CUIDADO("Ten cuidado", "#FFD700", 2),
    NECESITAS_AYUDA("Necesitas ayuda", "#FFA500", 3),
    REACCIONA("Reacciona", "#FF4444", 4);
    
    private final String descripcion;
    private final String color;
    private final int orden;
    
    NivelViolencia(String descripcion, String color, int orden) {
        this.descripcion = descripcion;
        this.color = color;
        this.orden = orden;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public String getColor() {
        return color;
    }
    
    public int getOrden() {
        return orden;
    }
}
