public class Main {
    public static void main(String[] args) {
        ValidadorReserva validador = new ValidadorReserva();

        GestorReservas gestorConsola = new GestorReservas(validador, new NotificacionConsola());
        GestorReservas gestorCorreo = new GestorReservas(validador, new NotificacionCorreo());

        Reserva r1 = new Reserva("RES-01", "Ana Ruiz", 3, 45.00);
        Reserva r2 = new Reserva("RES-02", "Luis Vera", 2, 60.00);
        Reserva r3 = new Reserva("RES-03", "", 0, 50.00);

        System.out.println(gestorConsola.procesar(r1));
        System.out.println(gestorCorreo.procesar(r2));
        System.out.println(gestorConsola.procesar(r3));
    }
}
