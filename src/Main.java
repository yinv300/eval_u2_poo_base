public class Main {
    public static void main(String[] args) {
        ServicioPreventivo s1 = new ServicioPreventivo("SRV-01", "Mantenimiento Calibracion", 35.0, 15.0);
        ServicioCorrectivo s2 = new ServicioCorrectivo("SRV-02", "Reparacion Placa Control", 40.0, 2, 22.5);

        System.out.println("Servicio 1: " + s1.obtenerResumen());
        System.out.println("Servicio 2: " + s2.obtenerResumen());

        OrdenTrabajo orden = new OrdenTrabajo("OT-2026-01", "Planta Procesadora");
        orden.agregarServicio(s1, 2);
        orden.agregarServicio(s2, 1);
        orden.mostrarOrden();
    }
}
