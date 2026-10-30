package practicas_examen.u7_8;

import utils.Fecha;

import java.util.HashMap;

public class Oficial extends Ayudante{
    private HashMap<String, Integer> materiales;

    public Oficial(String nombre, String apellido, Fecha f, String aldeaOG, Taller taller, HashMap<String, Integer> materiales) {
        super(nombre, apellido, f, aldeaOG, taller);
        this.materiales = materiales;
    }

    public HashMap<String, Integer> getMateriales() {
        return materiales;
    }

    public void setMateriales(HashMap<String, Integer> materiales) {
        this.materiales = materiales;
    }


    @Override
    public void prepararEstacionTrabajo() {
        for(Integer i : materiales.values()){
            if(i >1){
                System.out.println(materiales.keySet());
            }
        }
    }


    public void fabricar(Regalo r) throws NoTenesEseMaterialException{
        for(String s: r.getMateriales().keySet()){
            if(!materiales.containsKey(s)){
                throw new NoTenesEseMaterialException("no tenes ese material");
            }
        }
    }
}
