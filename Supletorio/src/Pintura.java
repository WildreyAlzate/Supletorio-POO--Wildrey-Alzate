public class Pintura extends Piezas {
    private final String t;
    private final double area;

    public Pintura(String id, String n, String a, int an, double cb, String t, double area) {
        super(id, n, a, an, cb);
        this.t = t;
        this.area = area;
    }

    @Override
    public double costoMantenimientoMensual() {
        return getCostoBase() + area * 20.0;
    }
}
