package factory;

import interfaces.Notificador;
import interfaces.Configurador;
import interfaces.Plantilla;
import providers.push.FirebaseNotificador;
import providers.push.FirebaseConfigurador;
import providers.push.OneSignalNotificador;
import impl.FallbackNotificador;
import impl.SimplePlantilla;

public class FirebaseFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new FallbackNotificador(new FirebaseNotificador(), new OneSignalNotificador());
    }

    @Override
    public Configurador crearConfigurador() {
        return new FirebaseConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new SimplePlantilla();
    }
}
