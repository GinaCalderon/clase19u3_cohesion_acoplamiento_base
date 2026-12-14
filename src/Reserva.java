public class Reserva {
    private final String codigo;
    private final String huesped;
    private final int noches;
    private final double tarifaNoche;

    public Reserva(String codigo, String huesped, int noches, double tarifaNoche) {
        this.codigo = codigo;
        this.huesped = huesped;
        this.noches = noches;
        this.tarifaNoche = tarifaNoche;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getHuesped() {
        return huesped;
    }

    public int getNoches() {
        return noches;
    }

    public double getTarifaNoche() {
        return tarifaNoche;
    }

    public double calcularTotal() {
        return noches * tarifaNoche;
    }
}
