package UNIDADES1_4;

public enum Zona {
    URBANA("Z-01",50), SUBURBANA("Z-02",60), INDUSTRIAL("Z-03",30), PUERTO("Z-04",40);

    private String codigoarea;
    private int velmax;

    Zona(String codigoarea, int velmax) {
        this.codigoarea = codigoarea;
        this.velmax = velmax;
    }

    public String getCodigoarea() {
        return codigoarea;
    }

    public void setCodigoarea(String codigoarea) {
        this.codigoarea = codigoarea;
    }

    public int getVelmax() {
        return velmax;
    }

    public void setVelmax(int velmax) {
        this.velmax = velmax;
    }
}
