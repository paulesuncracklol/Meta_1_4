package providers.sms;

import interfaces.Configurador;

public class NexmoConfigurador implements Configurador {
    private String apiKey;
    private String apiSecret;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros.length > 0 ? parametros[0] : "";
        this.apiSecret = parametros.length > 1 ? parametros[1] : "";
    }

    @Override
    public String obtenerConfiguracion() {
        return "Nexmo - API Key: " + apiKey + ", Secret: " + apiSecret;
    }
}
