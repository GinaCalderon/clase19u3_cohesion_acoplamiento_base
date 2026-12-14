// ARCHIVO DE REFERENCIA PARA ANALISIS (TA): NO SE EDITA EN LA PRACTICA.
// Observa la baja cohesion y el alto acoplamiento al mezclar validacion, calculo y envio fijo.
import java.util.Locale;

public class ReservaAcoplada {
    public String registrar(String codigo, String huesped, int noches, double tarifa) {
        if (huesped == null || huesped.trim().isEmpty() || noches <= 0) {
            return "Reserva invalida: " + codigo;
        }
        double total = noches * tarifa;
        // Acoplado directamente a la salida en consola sin permitir cambiar de canal
        return "[Consola Fija] " + codigo + " - " + huesped + " ($" + String.format(Locale.US, "%.2f", total) + ")";
    }
}
