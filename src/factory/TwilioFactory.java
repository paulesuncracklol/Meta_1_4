package factory;

import interfaces.Notificador;
import interfaces.Configurador;
import interfaces.Plantilla;
import providers.sms.TwilioNotificador;
import providers.sms.TwilioConfigurador;
import providers.sms.NexmoNotificador;
import impl.FallbackNotificador;
import impl.SimplePlantilla;

public class TwilioFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new FallbackNotificador(new TwilioNotificador(), new NexmoNotificador());
    }

    @Override
    public Configurador crearConfigurador() {
        return new TwilioConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new SimplePlantilla();
    }
}
