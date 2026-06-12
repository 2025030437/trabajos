import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Notificacion> lista = new ArrayList<>();

        lista.add(new CorreoElectronico("Juan", "Tu estado de cuenta ya está listo.", "Estado de Cuenta"));
        lista.add(new MensajeSMS("Maria", "1234", "+52111111"));
        lista.add(new MensajeSMS("Carlos", "Este es un mensaje de texto sumamente largo que va a pasar los cincuenta caracteres para activarse.", "+52222222"));
        lista.add(new NotificacionPush("Ana", "Tu repartidor llegó.", "TOKEN-XYZ123"));
        for (Notificacion n : lista) {
            n.enviar();
        }
    }
}