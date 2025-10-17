package rpg.combate;

import java.util.ArrayList;
import java.util.List;

public class AtaqueResultado {
    public final int danoTotal;
    public final boolean esquivado;
    public final boolean area;
    public final List<String> logs = new ArrayList<>();

    public AtaqueResultado(int danoTotal, boolean esquivado, boolean area) {
        this.danoTotal = danoTotal;
        this.esquivado = esquivado;
        this.area = area;
    }

    public AtaqueResultado addLog(String s) {
        logs.add(s);
        return this;
    }
}
