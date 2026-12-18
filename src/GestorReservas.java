import java.util.Locale;

// TODO 4 (Bajo Acoplamiento por Constructor): Validar usando validador y notificar usando notificacion.
public class GestorReservas {
    private final ValidadorReserva validador;
    private final ServicioNotificacion notificacion;

    public GestorReservas(ValidadorReserva validador, ServicioNotificacion notificacion) {
        this.validador = validador;
        this.notificacion = notificacion;
    }

    public String procesar(Reserva reserva) {
        String codigo = (reserva != null) ? reserva.getCodigo() : "SIN_CODIGO";

        if (!validador.esValida(reserva)) {
            return "Reserva invalida: " + codigo;
        }

        String mensaje = String.format(
                Locale.US,
                "%s - %s ($%.2f)",
                reserva.getCodigo(),
                reserva.getHuesped(),
                reserva.calcularTotal());

        return notificacion.enviar(mensaje);
    }
}
