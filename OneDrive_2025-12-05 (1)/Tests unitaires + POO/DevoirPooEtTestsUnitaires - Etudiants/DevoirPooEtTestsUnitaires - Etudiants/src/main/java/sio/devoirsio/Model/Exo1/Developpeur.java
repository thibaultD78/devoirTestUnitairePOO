package sio.devoirsio.Model.Exo1;

public class Developpeur implements ISalaire,Comparable<Developpeur> {

    private int idDevelopper;
    private String nomDevelopper;

    public Developpeur(int idDevelopper,String nomDevelopper ) {
        this.nomDevelopper = nomDevelopper;
        this.idDevelopper = idDevelopper;
    }

    public int getIdDevelopper() {
        return idDevelopper;
    }

    public String getNomDevelopper() {
        return nomDevelopper;
    }
    public String getInfos(){
        return this.nomDevelopper+"-";
    }

    @Override
    public double calculerSalaire() {
        return 1500;
    }

    @Override
    public int compareTo(Developpeur o) {
        return Double.compare(this.calculerSalaire(),o.calculerSalaire());;
    }
}
