package providers.email;

import interfaces.Configurador;

public class SendGridConfigurador implements Configurador {
    private String apiKey;
    private String dominio;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros.length > 0 ? parametros[0] : "";
        this.dominio = parametros.length > 1 ? parametros[1] : "";
    }

    @Override
    public String obtenerConfiguracion() {
        return "SendGrid - API Key: " + apiKey + ", Dominio: " + dominio;
    }
}
