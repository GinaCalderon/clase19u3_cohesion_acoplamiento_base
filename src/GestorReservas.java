import java.util.Locale;

// TODO 4 (Bajo Acoplamiento por Constructor): Validar usando validador y notificar usando notificacion.
// Si no es valida, retornar "Reserva invalida: " + reserva.getCodigo().
// Si es valida, retornar notificacion.enviar(codigo + " - " + huesped + " ($" + total con 2 decimales + ")").
public class GestorReservas {
    @SuppressWarnings("unused")
    private final ValidadorReserva validador;
    @SuppressWarnings("unused")
    private final ServicioNotificacion notificacion;

    public GestorReservas(ValidadorReserva validador, ServicioNotificacion notificacion) {
        this.validador = validador;
        this.notificacion = notificacion;
    }

    public String procesar(Reserva reserva) {
        String codigo = (reserva != null) ? reserva.getCodigo() : "SIN_CODIGO";
        return "PENDIENTE_GESTOR | " + codigo;
    }
}
