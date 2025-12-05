package sio.devoirsio.Model.Exo1;

public class DeveloppeurJunior extends Developpeur
{
    public double tarifHoraires;
    public int nbHeures;

    public DeveloppeurJunior( int idDevelopper,String nomDevelopper,double tarifHoraires,int nbHeures) {
        super( idDevelopper,nomDevelopper);
        this.nbHeures=nbHeures;
        this.tarifHoraires=tarifHoraires;
    }


    @Override
    public String getInfos() {
        return super.getInfos()+this.tarifHoraires+"-"+this.nbHeures;
    }

    @Override
    public double calculerSalaire() {
        return super.calculerSalaire()+this.nbHeures*this.tarifHoraires;
    }

    public double getTarifHoraires() {
        return tarifHoraires;
    }

    public int getNbHeures() {
        return nbHeures;
    }
}
