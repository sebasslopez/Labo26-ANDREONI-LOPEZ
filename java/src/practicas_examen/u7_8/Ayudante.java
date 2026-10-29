package practicas_examen.u7_8;

import personas.Persona;
import utils.Fecha;

public  abstract class Ayudante extends Persona {
    private String aldeaOG;
    private Taller taller;

    public Ayudante(String nombre, String apellido, Fecha f, String aldeaOG, Taller taller) {
        super(nombre, apellido, f);
        this.aldeaOG = aldeaOG;
        this.taller = taller;
    }

    public String getAldeaOG() {
        return aldeaOG;
    }

    public void setAldeaOG(String aldeaOG) {
        this.aldeaOG = aldeaOG;
    }

    public Taller getTaller() {
        return taller;
    }

    public void setTaller(Taller taller) {
        this.taller = taller;
    }

    public  abstract void prepararEstacionTrabajo();
    public abstract void fabricacionYenvoltura();
}
