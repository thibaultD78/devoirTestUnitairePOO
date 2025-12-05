package sio.devoirsio.Model.Exo1;

import java.util.ArrayList;

public class DeveloppeurSenior extends Developpeur
{
    private Specialite laSpecialite;
    private ArrayList <Mission> lesMissions;

    public DeveloppeurSenior( int idDevelopper,String nomDevelopper, Specialite laSpecialite) {
        super(idDevelopper,nomDevelopper );
        this.laSpecialite=laSpecialite;
        lesMissions=new ArrayList<>();
    }

    @Override
    public String getInfos() {
        return super.getInfos()+ this.lesMissions.size()+"-"+this.laSpecialite.getNomSpecialite();
    }

    @Override
    public double calculerSalaire() {
        double coutTotal=0;
        for(Mission mission : lesMissions){
            coutTotal+=mission.getDuree()*laSpecialite.getTarif();
        }
        return coutTotal;
    }
    public void ajouterMission(Mission m){
        lesMissions.add(m);
    }
}
