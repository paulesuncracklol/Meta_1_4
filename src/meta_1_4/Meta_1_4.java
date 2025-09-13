/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package meta_1_4;

/**
 *
 * @author paulc
 */
import factory.SendGridFactory;
import factory.TwilioFactory;
import factory.FirebaseFactory;
import factory.NotificacionFactory;
public class Meta_1_4 {
    public static void main(String[] args) {
        NotificacionFactory factory = new SendGridFactory();
        SistemaNotificaciones sistema = new SistemaNotificaciones(factory);
        sistema.inicializar();
        String[] configEmail = {"SG-123456","miempresa.com"};
        sistema.configurarSistema(configEmail);
        sistema.probarPlantilla("Su pedido ha sido enviado");
        sistema.enviarNotificacion("cliente@email.com","Su orden #1234 esta lista");
    }
}

