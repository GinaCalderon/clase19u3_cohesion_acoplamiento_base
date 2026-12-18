// TODO 1 (Alta Cohesion): Implementar la validacion exclusiva de datos de una Reserva.
// Debe retornar true solo cuando reserva != null, huesped no este vacio y noches > 0.
public class ValidadorReserva {
    public boolean esValida(Reserva reserva) {
        return reserva != null
                && reserva.getHuesped() != null
                && !reserva.getHuesped().trim().isEmpty()
                && reserva.getNoches() > 0;
    }
}
