package UNIDADES1_4;

import java.util.ArrayList;

public class PoliMotors {
    private int id;

    public PoliMotors( int id) {

        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Vehiculo masviejo(Vehiculo v1, Vehiculo v2){
        if(v1.getUltimarevision().isBefore(v2.getUltimarevision())){
            return v1;
        }
        return v2;
    }

    public ArrayList<Vehiculo> mismamarca(ArrayList<Vehiculo>vehiculos1 , String marca){
        for( Vehiculo v : Sistema.getVehiculos()){
            if(v.getMarca().equals(marca)){
                vehiculos1.add(v);
            }
        }
        return vehiculos1;
    }
    public void agregarvehiculo(Vehiculo v1){
        Sistema.getVehiculos().add(v1);
    }


    public VehiculoUrbano masbateria(VehiculoUrbano v2) {
        VehiculoUrbano masbateria = null;
        for (VehiculoUrbano v : Sistema.getVehiculos()) {
            if (v.getNivelbateria() > v2.getNivelbateria()) {
                masbateria = v;
            } else {
                masbateria = v2;
            }
            
        }
        return masbateria;
    }


    public int nchasis (VehiculoUrbano v) {
      return  masbateria(v).getNivelbateria();
    }

    public int cantidadzona(Zona z){
        int cantzona=0;
        for(Vehiculo v : Sistema.getVehiculos()){
            if(v.getAsignada().equals(z)){
                cantzona++;
            }
        }
        return cantzona;
    }

    public Vehiculo primervehiculo(){
      return  Sistema.getVehiculos().get(0);
    }

    public Vehiculo delmedio(){
       return Sistema.getVehiculos().get((Sistema.getVehiculos().size()/2));
    }

    public ArrayList<Vehiculo> ultimos3(){
        ArrayList<Vehiculo> ultimos3= new ArrayList<>();
      for(int i=Sistema.getVehiculos().size()-3; i< Sistema.getVehiculos().size();i++){
            ultimos3.add(Sistema.getVehiculos().get(i));
      }
      return ultimos3;
    }


}
