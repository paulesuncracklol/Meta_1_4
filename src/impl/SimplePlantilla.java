package impl;
import interfaces.Plantilla;
public class SimplePlantilla implements Plantilla {
    private String estilo = "normal";
    @Override
    public String aplicarPlantilla(String mensaje) {
        if ("urgente".equalsIgnoreCase(estilo)) {
            return "[URGENTE] " + mensaje;
        } else if ("info".equalsIgnoreCase(estilo)) {
            return "[INFO] " + mensaje;
        }
        return mensaje;
    }
    @Override
    public void setEstilo(String estilo) { this.estilo = estilo; }
}
