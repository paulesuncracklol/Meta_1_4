package providers.push;

import interfaces.Notificador;

public class OneSignalNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Enviando push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Push enviado exitosamente via OneSignal");
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexion API...");
        return true;
    }
}
