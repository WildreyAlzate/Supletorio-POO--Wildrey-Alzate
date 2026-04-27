import java.util.*;

public class Museo {
    private Map registro = new HashMap();

    public void reg(Piezas p) {
        if (p == null) throw new IllegalArgumentException("nula");
        if (registro.containsKey(p.getId())) throw new IllegalStateException("dup");
        registro.put(p.getId(), p);
    }

    public Piezas get(String id) {
        return (Piezas) registro.get(id);
    }
}
