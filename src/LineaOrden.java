import java.util.Locale;

public class LineaOrden {
    private Facturable servicio;
    private int cantidad;

    public LineaOrden(Facturable servicio, int cantidad) {
        this.servicio = servicio;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return servicio.calcularCosto() * cantidad;
    }

    public String obtenerLinea() {
        return servicio.obtenerResumen() + " x" + cantidad + " -> $" + String.format(Locale.US, "%.2f", calcularSubtotal());
    }
}
