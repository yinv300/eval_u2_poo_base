public abstract class ServicioBase implements Facturable {
    protected String codigo;
    protected String descripcion;
    protected double tarifaBase;

    public ServicioBase(String codigo, String descripcion, double tarifaBase) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.tarifaBase = tarifaBase >= 0 ? tarifaBase : 0.0;
    }

    public String getCodigo() {
        return codigo;
    }

    @Override
    public String obtenerResumen() {
        return codigo + " - " + descripcion;
    }

    @Override
    public abstract double calcularCosto();
}
