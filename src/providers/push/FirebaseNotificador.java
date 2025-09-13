package providers.push;

import interfaces.Notificador;

public class FirebaseNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Firebase] Enviando push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push enviado exitosamente via Firebase");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Firebase] Verificando conexion API...");
        return true;
    }
}
