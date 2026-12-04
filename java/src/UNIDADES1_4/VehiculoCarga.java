package UNIDADES1_4;

import java.time.LocalDate;

public class VehiculoCarga extends Vehiculo{
    private int presionneumaticos;
    private int tempmotor;

    public VehiculoCarga(String modelo, String marca, int codigoid, String firmamarca, LocalDate ultimarevision, int nchasis, Zona asignada, int presionneumaticos, int tempmotor) {
        super(modelo, marca, codigoid, firmamarca, ultimarevision, nchasis, asignada);
        this.presionneumaticos = presionneumaticos;
        this.tempmotor = tempmotor;
    }

    public int getTempmotor() {
        return tempmotor;
    }

    public void setTempmotor(int tempmotor) {
        this.tempmotor = tempmotor;
    }

    public int getPresionneumaticos() {
        return presionneumaticos;
    }

    public void setPresionneumaticos(int presionneumaticos) {
        this.presionneumaticos = presionneumaticos;
    }


    @Override
    public String reportetecnico() {
       return "presion neumaticos: "+ presionneumaticos + "temperatura motor: "+ tempmotor;
    }
}
