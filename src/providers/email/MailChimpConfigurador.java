package providers.email;

import interfaces.Configurador;

public class MailChimpConfigurador implements Configurador {
    private String apiKey;
    private String listaId;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros.length > 0 ? parametros[0] : "";
        this.listaId = parametros.length > 1 ? parametros[1] : "";
    }

    @Override
    public String obtenerConfiguracion() {
        return "MailChimp - API Key: " + apiKey + ", Lista ID: " + listaId;
    }
}
