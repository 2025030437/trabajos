public class CorreoElectronico extends Notificacion {
    private String asunto;

    public CorreoElectronico(String dest, String msj, String asunto) {
        super(dest, msj);
        this.asunto = asunto;
    }

    @Override
    public void enviar() {
        System.out.println("Correo a: " + getDestinatario() + " | Asunto: " + asunto + " | Mensaje: " + getMensaje());
    }
}