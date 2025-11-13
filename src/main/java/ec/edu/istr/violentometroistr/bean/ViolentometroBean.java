/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.istr.violentometroistr.bean;


import ec.edu.istr.violentometroistr.modelo.NivelViolencia;
import ec.edu.istr.violentometroistr.modelo.Situacion;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.*;


/**
 *
 * @author jhonatan
 */

@Named
@SessionScoped
public class ViolentometroBean implements Serializable {
    
    private String vista = "ella"; // ella o el
    private int pagina = 1;
    private Map<String, List<Situacion>> situacionesPorNivel;
    private List<String> respuestasUsuario;
    
    @PostConstruct
    public void init() {
        respuestasUsuario = new ArrayList<>();
        inicializarSituaciones();
    }
    
    private void inicializarSituaciones() {
        situacionesPorNivel = new LinkedHashMap<>();
        
        // ALERTA (Verde claro)
        List<Situacion> alerta = Arrays.asList(
            new Situacion("Bromas hirientes", NivelViolencia.ALERTA),
            new Situacion("Chantajear", NivelViolencia.ALERTA),
            new Situacion("Mentir o engañar", NivelViolencia.ALERTA),
            new Situacion("Ignorar o no responder mensajes", NivelViolencia.ALERTA),
            new Situacion("Controlar tu ropa", NivelViolencia.ALERTA)
        );
        
        // TEN CUIDADO (Amarillo)
        List<Situacion> cuidado = Arrays.asList(
            new Situacion("Culparte de sus acciones", NivelViolencia.CUIDADO),
            new Situacion("Revisar tu celular sin permiso", NivelViolencia.CUIDADO),
            new Situacion("Criticar tu cuerpo o apariencia", NivelViolencia.CUIDADO),
            new Situacion("Prohibirte ver a amigos o familia", NivelViolencia.CUIDADO),
            new Situacion("Celos excesivos", NivelViolencia.CUIDADO)
        );
        
        // NECESITAS AYUDA (Naranja)
        List<Situacion> necesitasAyuda = Arrays.asList(
            new Situacion("Controlar tu dinero", NivelViolencia.NECESITAS_AYUDA),
            new Situacion("Humillarte en público", NivelViolencia.NECESITAS_AYUDA),
            new Situacion("Destruir tus pertenencias", NivelViolencia.NECESITAS_AYUDA),
            new Situacion("Amenazar con hacerse daño", NivelViolencia.NECESITAS_AYUDA),
            new Situacion("Empujar o jalonear", NivelViolencia.NECESITAS_AYUDA)
        );
        
        // REACCIONA (Rojo)
        List<Situacion> reacciona = Arrays.asList(
            new Situacion("Golpes o bofetadas", NivelViolencia.REACCIONA),
            new Situacion("Forzarte a tener relaciones sexuales", NivelViolencia.REACCIONA),
            new Situacion("Amenazar de muerte", NivelViolencia.REACCIONA),
            new Situacion("Intentar asfixiarte o ahorcarte", NivelViolencia.REACCIONA),
            new Situacion("Usar armas para intimidarte", NivelViolencia.REACCIONA)
        );
        
        situacionesPorNivel.put("ALERTA", alerta);
        situacionesPorNivel.put("CUIDADO", cuidado);
        situacionesPorNivel.put("NECESITAS_AYUDA", necesitasAyuda);
        situacionesPorNivel.put("REACCIONA", reacciona);
    }
    
    public List<Situacion> getSituacionesActuales() {
        return switch(pagina) {
            case 1 -> situacionesPorNivel.get("ALERTA");
            case 2 -> situacionesPorNivel.get("CUIDADO");
            case 3 -> situacionesPorNivel.get("NECESITAS_AYUDA");
            case 4 -> situacionesPorNivel.get("REACCIONA");
            default -> new ArrayList<>();
        };
    }
    
    public String getNivelActual() {
        return switch(pagina) {
            case 1 -> "ALERTA - Atención";
            case 2 -> "TEN CUIDADO - La situación puede empeorar";
            case 3 -> "NECESITAS AYUDA - Es momento de buscar apoyo";
            case 4 -> "REACCIONA - Estás en peligro";
            default -> "";
        };
    }
    
    public String getColorNivel() {
        return switch(pagina) {
            case 1 -> "#90EE90"; // Verde claro
            case 2 -> "#FFD700"; // Amarillo
            case 3 -> "#FFA500"; // Naranja
            case 4 -> "#FF4444"; // Rojo
            default -> "#FFFFFF";
        };
    }
    
    public String siguiente() {
        if (pagina < 4) {
            pagina++;
            return "violentometro?faces-redirect=true&view=" + vista + "&p=" + pagina;
        }
        return "resultado?faces-redirect=true";
    }
    
    public String anterior() {
        if (pagina > 1) {
            pagina--;
            return "violentometro?faces-redirect=true&view=" + vista + "&p=" + pagina;
        }
        return null;
    }
    
    public void registrarRespuesta(String situacion, boolean experimenta) {
        if (experimenta) {
            respuestasUsuario.add(situacion);
        }
    }
    
    // Getters y Setters
    public String getVista() {
        return vista;
    }
    
    public void setVista(String vista) {
        this.vista = vista;
    }
    
    public int getPagina() {
        return pagina;
    }
    
    public void setPagina(int pagina) {
        this.pagina = pagina;
    }
    
    public List<String> getRespuestasUsuario() {
        return respuestasUsuario;
    }
}