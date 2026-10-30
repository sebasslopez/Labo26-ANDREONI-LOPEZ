package practicas_examen.u7_8;

import utils.Fecha;

import java.util.HashMap;
import java.util.HashSet;

public class SistPoloNorte {
    private HashSet<Ayudante> ayudantes;
    private HashSet<Regalo> regalos;

    public SistPoloNorte(HashSet<Ayudante> ayudantes, HashSet<Regalo> regalos) {
        this.ayudantes = ayudantes;
        this.regalos = regalos;
    }

    public HashSet<Ayudante> getAyudantes() {
        return ayudantes;
    }

    public void setAyudantes(HashSet<Ayudante> ayudantes) {
        this.ayudantes = ayudantes;
    }

    public HashSet<Regalo> getRegalos() {
        return regalos;
    }

    public void setRegalos(HashSet<Regalo> regalos) {
        this.regalos = regalos;
    }

    static void main(String[] args) {
        Aprendiz a1 = new Aprendiz("a","b",new Fecha(30,10,2026),"lala",Taller.DORADO,new HashSet<>());
        Aprendiz a2 = new Aprendiz("a","b",new Fecha(31,10,2026),"lala",Taller.ROJO,new HashSet<>());
        Aprendiz a3 = new Aprendiz("a","b",new Fecha(1,11,2026),"lala",Taller.VERDE,new HashSet<>());

        Oficial o1 = new Oficial("a","b",new Fecha(2,11,2026),"nen",Taller.ROJO,new HashMap<>());
        Oficial o2 = new Oficial("a","b",new Fecha(3,11,2026),"nen",Taller.VERDE,new HashMap<>());
        Oficial o3 = new Oficial("a","b",new Fecha(4,11,2026),"nen",Taller.DORADO,new HashMap<>());

        MaestroArtesano ma1= new MaestroArtesano("a","b",new Fecha(5,11,2026),"ugh",Taller.VERDE,120);
        MaestroArtesano ma2= new MaestroArtesano("a","b",new Fecha(6,11,2026),"ugh",Taller.DORADO,120);
        MaestroArtesano ma3= new MaestroArtesano("a","b",new Fecha(7,11,2026),"ugh",Taller.ROJO,120);

        Regalo r1= new Regalo(new HashMap<>(), TipoRegalo.GRANDE);
        Regalo r2= new Regalo(new HashMap<>(), TipoRegalo.MEDIANO);
        Regalo r3= new Regalo(new HashMap<>(), TipoRegalo.PEQUEÑO);

        SistPoloNorte s = new SistPoloNorte(new HashSet<>(),new HashSet<>());


        try{
            a1.envolverr(r1);
        } catch (MaterialProhibidoException e) {
            System.out.println(e.getMessage());
        }

        try{
            o1.fabricar(r2);
        } catch (NoTenesEseMaterialException e) {
            System.out.println(e.getMessage());
        }
       a2.prepararEstacionTrabajo();
       o2.prepararEstacionTrabajo();
       ma1.tiempotareas(100);
       ma2.prepararEstacionTrabajo();

    }

}
