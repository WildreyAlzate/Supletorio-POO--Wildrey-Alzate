public abstract class Piezas {
    private final String id;
    private final String nombre;
    private final String autor;
    private final int año;
    private final double costoBase;

    public Piezas(String id, String nombre, String autor, int año, double costoBase) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID inválido");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre inválido");
        if (costoBase < 0) throw new IllegalArgumentException("Costo base no puede ser negativo");
        this.id = id;
        this.nombre = nombre;
        this.autor = autor;
        this.año = año;
        this.costoBase = costoBase;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getAutor() { return autor; }
    public int getAño() { return año; }
    public double getCostoBase() { return costoBase; }

    public abstract double costoMantenimientoMensual();

    @Override
    public String toString() {
        return String.format("[%sid=%s, nombre=%s, autor=%s, año=%s, costoBase=%s]",
                this.getClass().getSimpleName(), id, nombre, autor, año, costoBase);
    }
}

