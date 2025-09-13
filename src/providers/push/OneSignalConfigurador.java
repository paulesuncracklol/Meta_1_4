package providers.push;

import interfaces.Configurador;

public class OneSignalConfigurador implements Configurador {
    private String appId;
    private String apiKey;

    @Override
    public void configurar(String[] parametros) {
        this.appId = parametros.length > 0 ? parametros[0] : "";
        this.apiKey = parametros.length > 1 ? parametros[1] : "";
    }

    @Override
    public String obtenerConfiguracion() {
        return "OneSignal - AppId: " + appId + ", API Key: " + apiKey;
    }
}
