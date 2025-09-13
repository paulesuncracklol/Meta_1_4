package providers.push;

import interfaces.Configurador;

public class FirebaseConfigurador implements Configurador {
    private String serviceAccountPath;

    @Override
    public void configurar(String[] parametros) {
        this.serviceAccountPath = parametros.length > 0 ? parametros[0] : "";
    }

    @Override
    public String obtenerConfiguracion() {
        return "Firebase - ServiceAccount: " + serviceAccountPath;
    }
}
