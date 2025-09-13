package impl;
import interfaces.Notificador;
public class FallbackNotificador implements Notificador {
    private final Notificador primary;
    private final Notificador secondary;
    public FallbackNotificador(Notificador primary, Notificador secondary) {
        this.primary = primary;
        this.secondary = secondary;
    }
    @Override
    public void enviar(String destinatario, String mensaje) {
        if (primary.verificarConexion()) {
            try { primary.enviar(destinatario, mensaje); return; }
            catch (RuntimeException ex) { System.out.println("[Fallback] Error primario: " + ex.getMessage()); }
        } else { System.out.println("[Fallback] Primario no disponible, usando secundario..."); }
        if (secondary.verificarConexion()) secondary.enviar(destinatario, mensaje);
        else System.out.println("[Fallback] Secundario también no disponible.");
    }
    @Override
    public boolean verificarConexion() { return primary.verificarConexion() || secondary.verificarConexion(); }
}
