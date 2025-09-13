package providers.email;

import interfaces.Notificador;

public class MailChimpNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[MailChimp] Enviando email a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Email enviado exitosamente via MailChimp");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[MailChimp] Verificando conexion API...");
        return true;
    }
}
