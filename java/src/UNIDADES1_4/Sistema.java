package UNIDADES1_4;

import java.util.ArrayList;

public abstract class Sistema {
 private String nombre;
 private  static ArrayList<Vehiculo> vehiculos;

    public Sistema(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static ArrayList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public static void setVehiculos(ArrayList<Vehiculo> vehiculos) {
        Sistema.vehiculos = vehiculos;
    }

    public static Vehiculo masviejo(Vehiculo v1, Vehiculo v2){
        if(v1.getUltimarevision().isBefore(v2.getUltimarevision())){
            return v1;
        }
        return v2;
    }

    public static ArrayList<Vehiculo> mismamarca(ArrayList<Vehiculo>vehiculos1 , String marca){
        for( Vehiculo v : vehiculos){
            if(v.getMarca().equals(marca)){
                vehiculos1.add(v);
            }
        }
        return vehiculos1;
    }
}
