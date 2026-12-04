package UNIDADES1_4;

import java.time.LocalDate;
import java.util.ArrayList;

public class VehiculoUrbano  extends Vehiculo{
    private int maxasientos;
    private ArrayList<String> camaras;
    private int nivelbateria;

    public VehiculoUrbano(String modelo, String marca, int codigoid, String firmamarca, LocalDate ultimarevision, int nchasis, Zona asignada, int maxasientos, ArrayList<String> camaras, int nivelbateria) {
        super(modelo, marca, codigoid, firmamarca, ultimarevision, nchasis, asignada);
        this.maxasientos = maxasientos;
        this.camaras = camaras;
        this.nivelbateria = nivelbateria;
    }

    public int getMaxasientos() {
        return maxasientos;
    }

    public void setMaxasientos(int maxasientos) {
        this.maxasientos = maxasientos;
    }

    public ArrayList<String> getCamaras() {
        return camaras;
    }

    public void setCamaras(ArrayList<String> camaras) {
        this.camaras = camaras;
    }

    public int getNivelbateria() {
        return nivelbateria;
    }

    public void setNivelbateria(int nivelbateria) {
        this.nivelbateria = nivelbateria;
    }


    @Override
    public String reportetecnico() {
        return "cant camaras:" + camaras.size() + "nivel bateria: "+ nivelbateria;
    }
}
