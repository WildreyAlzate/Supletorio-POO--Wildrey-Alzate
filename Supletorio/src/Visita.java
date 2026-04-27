import java.util.*;

public class Visita {
    public static final int max = 5;
    private List piezas = new ArrayList();
    private String guia;
    private double tarifa;

    public Visita(String id, String guia, double tarifa) {
        this.guia = guia;
        this.tarifa = tarifa;
    }

    public void add(Piezas p) {
    if (piezas.size() >= max) throw new RuntimeException("max");
        for (Object o : piezas) if (o == p) throw new RuntimeException("dup");
        piezas.add(p);
    }

    public double costo() {
        double s = tarifa;
        for (Object o : piezas) {
            Piezas.Piezas p = (Piezas) o;
            s += p.costoMantenimientoMensual();
        }
        return s;
    }

    @Override
    public String toString() {
        return "Visita guia=" + guia + " costo=" + costo();
    }
}
