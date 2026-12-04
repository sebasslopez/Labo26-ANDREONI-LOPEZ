package UNIDADES1_4;

import java.time.LocalDate;

public abstract class Vehiculo {
    private String modelo;
    private   int nchasis;
    private LocalDate ultimarevision;
    private String firmamarca;
    private Zona asignada;
    private int codigoid;
    private String marca;


    public Vehiculo(String modelo, String marca, int codigoid, String firmamarca, LocalDate ultimarevision, int nchasis, Zona asignada) {
        this.modelo = modelo;
        this.marca = marca;
        this.codigoid = codigoid;
        this.firmamarca = firmamarca;
        this.ultimarevision = ultimarevision;
        this.nchasis = nchasis;
        this.asignada = asignada;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public LocalDate getUltimarevision() {
        return ultimarevision;
    }

    public void setUltimarevision(LocalDate ultimarevision) {
        this.ultimarevision = ultimarevision;
    }

    public int getNchasis() {
        return nchasis;
    }

    public void setNchasis(int nchasis) {
        this.nchasis = nchasis;
    }

    public String getFirmamarca() {
        return firmamarca;
    }

    public void setFirmamarca(String firmamarca) {
        this.firmamarca = firmamarca;
    }

    public Zona getAsignada() {
        return asignada;
    }

    public void setAsignada(Zona asignada) {
        this.asignada = asignada;
    }


    public int getCodigoid() {
        return codigoid;
    }

    public void setCodigoid(int codigoid) {
        this.codigoid = codigoid;
    }



    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    public abstract String reportetecnico();

    public String informacion(){
        return "Chasis: "+ nchasis+" Código:"+ codigoid;
    }
}


