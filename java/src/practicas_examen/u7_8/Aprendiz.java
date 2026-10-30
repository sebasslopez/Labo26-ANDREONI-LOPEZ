package practicas_examen.u7_8;

import utils.Fecha;

import java.util.HashSet;

public class Aprendiz extends Ayudante{
private HashSet<String> prohibidos;

    public Aprendiz(String nombre, String apellido, Fecha f, String aldeaOG, Taller taller, HashSet<String> prohibidos) {
        super(nombre, apellido, f, aldeaOG, taller);
        this.prohibidos = prohibidos;
    }

    public HashSet<String> getProhibidos() {
        return prohibidos;
    }

    public void setProhibidos(HashSet<String> prohibidos) {
        this.prohibidos = prohibidos;
    }

    @Override
    public void prepararEstacionTrabajo() {
        System.out.println("guarde los materiales");
        for( String s : prohibidos){
            System.out.println(s);
        }
    }


    public void envolverr(Regalo r) throws MaterialProhibidoException {
        for(String s: r.getMateriales().keySet()) {
            if (prohibidos.contains(s)) {
                throw new MaterialProhibidoException("no podes usar esos materiales");
            }
        }
    }
}
