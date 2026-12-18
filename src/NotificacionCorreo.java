// TODO 3: Implementar ServicioNotificacion devolviendo "[Correo] " + mensaje.
public class NotificacionCorreo implements ServicioNotificacion {
    @Override
    public String enviar(String mensaje) {
        return "[Correo] " + mensaje;
    }
}