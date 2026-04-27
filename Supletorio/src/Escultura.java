public class Escultura extends Piezas {
    private final String mat;
    private final double pesoKg;

    public Escultura(String id, String n, String a, int an, double cb, String mat, double pesoKg) {
        super(id, n, a, an, cb);
        this.mat = mat;
        this.pesoKg = pesoKg;
    }

    @Override
    public double costoMantenimientoMensual() {
        return getCostoBase() + pesoKg * 10;
    }
}
