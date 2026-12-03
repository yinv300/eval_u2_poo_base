import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OrdenTrabajo {
    private String numeroOrden;
    private String cliente;
    private List<LineaOrden> lineas;

    public OrdenTrabajo(String numeroOrden, String cliente) {
        this.numeroOrden = numeroOrden;
        this.cliente = cliente;
        this.lineas = new ArrayList<>();
    }

    public void agregarServicio(Facturable servicio, int cantidad) {
        if (servicio != null && cantidad > 0) {
            lineas.add(new LineaOrden(servicio, cantidad));
        }
    }

    public double calcularTotal() {
        double total = 0.0;
        for (LineaOrden linea : lineas) {
            total += linea.calcularSubtotal();
        }
        return total;
    }

    public void mostrarOrden() {
        System.out.println("Orden " + numeroOrden + " | Cliente: " + cliente + " | Lineas: " + lineas.size());
        for (LineaOrden linea : lineas) {
            System.out.println(" - " + linea.obtenerLinea());
        }
        System.out.println("Total Orden: $" + String.format(Locale.US, "%.2f", calcularTotal()));
    }
}