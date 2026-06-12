public class NotificacionPush extends Notificacion {
    private String tokenDisp;

    public NotificacionPush(String dest, String msj, String tokenDisp) {
        super(dest, msj);
        this.tokenDisp = tokenDisp;
    }

    @Override
    public void enviar() {
        System.out.println("Push a Token: " + tokenDisp + " | Alerta: " + getMensaje());
    }
}