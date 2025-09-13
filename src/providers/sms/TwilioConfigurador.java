package providers.sms;

import interfaces.Configurador;

public class TwilioConfigurador implements Configurador {
    private String accountSid;
    private String authToken;

    @Override
    public void configurar(String[] parametros) {
        this.accountSid = parametros.length > 0 ? parametros[0] : "";
        this.authToken = parametros.length > 1 ? parametros[1] : "";
    }

    @Override
    public String obtenerConfiguracion() {
        return "Twilio - SID: " + accountSid + ", Token: " + authToken;
    }
}
