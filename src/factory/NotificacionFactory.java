package factory;
import interfaces.Notificador;
import interfaces.Configurador;
import interfaces.Plantilla;
public interface NotificacionFactory {
    Notificador crearNotificador();
    Configurador crearConfigurador();
    Plantilla crearPlantilla();
}