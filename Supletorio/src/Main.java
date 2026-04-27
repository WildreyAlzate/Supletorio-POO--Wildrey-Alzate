public class Main {
    public static void main(String[] args) {
        Museo m = new Museo();
        Piezas p1 = new Pintura("P1", "Obra", "Autor", 1990, 100, "oleo", 2.0);
        m.reg(p1);
        Visita v = new Visita("V1", "Guia", 30);
        v.add(p1);
        System.out.println(v);
    }
}
