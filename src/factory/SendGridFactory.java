package factory;

import interfaces.Notificador;
import interfaces.Configurador;
import interfaces.Plantilla;
import providers.email.SendGridNotificador;
import providers.email.SendGridConfigurador;
import providers.email.MailChimpNotificador;
import impl.FallbackNotificador;
import impl.SimplePlantilla;

public class SendGridFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        // Primario: SendGrid, Alternativo: MailChimp
        return new FallbackNotificador(new SendGridNotificador(), new MailChimpNotificador());
    }

    @Override
    public Configurador crearConfigurador() {
        return new SendGridConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new SimplePlantilla();
    }
}
