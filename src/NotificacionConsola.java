// TODO 2: Implementar ServicioNotificacion devolviendo "[Consola] " + mensaje.
public class NotificacionConsola implements ServicioNotificacion {
    @Override
    public String enviar(String mensaje) {
        return "[Consola] " + mensaje;
    }
}
