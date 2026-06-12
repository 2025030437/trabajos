public class MensajeSMS extends Notificacion {
    private String numTel;

    public MensajeSMS(String dest, String msj, String numTel) {
        super(dest, msj);
        this.numTel = numTel;
    }

    @Override
    public void enviar() {
        String texto = getMensaje();
        if (texto.length() > 50) {
            texto = texto.substring(0, 47) + "...";
        }
        System.out.println("SMS a: " + numTel + " (" + getDestinatario() + ") | Texto: " + texto);
    }
}