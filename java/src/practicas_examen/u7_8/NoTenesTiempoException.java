package practicas_examen.u7_8;

public class NoTenesTiempoException extends Exception{
   private int tiempo;

    public NoTenesTiempoException(String message, int tiempo) {
        super(message);
        this.tiempo = tiempo;
    }

    public int getTiempo() {
        return tiempo;
    }

    public void setTiempo(int tiempo) {
        this.tiempo = tiempo;
    }
}
