package practicas_examen.u7_8;

import utils.Fecha;

public class MaestroArtesano extends Ayudante {
    private int tiempoMax;

    public MaestroArtesano(String nombre, String apellido, Fecha f, String aldeaOG, Taller taller, int tiempoMax) {
        super(nombre, apellido, f, aldeaOG, taller);
        this.tiempoMax = 120;
    }

    public int getTiempoMax() {
        return tiempoMax;
    }

    public void setTiempoMax(int tiempoMax) {
        this.tiempoMax = tiempoMax;
    }


    @Override
    public void prepararEstacionTrabajo() {
        tiempoMax-=10;
        System.out.println("me quedan "+tiempoMax+" disponible ");
    }
}
