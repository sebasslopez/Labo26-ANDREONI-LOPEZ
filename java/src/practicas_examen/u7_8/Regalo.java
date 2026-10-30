package practicas_examen.u7_8;

import java.util.HashMap;
import java.util.HashSet;

public class Regalo {
    private HashMap<String,Integer> materiales;
    private TipoRegalo tiporegalo;

    public Regalo(HashMap<String, Integer> materiales, TipoRegalo tiporegalo) {
        this.materiales = materiales;
        this.tiporegalo = tiporegalo;
    }

    public HashMap<String, Integer> getMateriales() {
        return materiales;
    }

    public void setMateriales(HashMap<String, Integer> materiales) {
        this.materiales = materiales;
    }

    public TipoRegalo getTiporegalo() {
        return tiporegalo;
    }

    public void setTiporegalo(TipoRegalo tiporegalo) {
        this.tiporegalo = tiporegalo;
    }


}
