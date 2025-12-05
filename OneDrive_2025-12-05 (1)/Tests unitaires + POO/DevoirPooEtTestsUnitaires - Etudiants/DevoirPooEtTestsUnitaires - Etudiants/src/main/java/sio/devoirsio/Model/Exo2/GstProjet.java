package sio.devoirsio.Model.Exo2;

import java.util.ArrayList;

public class GstProjet
{
    private ArrayList<Projet> lesProjets;

    public GstProjet() {

        this.lesProjets = new ArrayList<>();
    }

    public void ajouterProjet(Projet projet)
    {
        lesProjets.add(projet);
    }

    // Cette méthode retourne le nombre de tâches
    // en fonction du développeur et de la priorité passés en paramètre
    public int getNbTachesDevPriorite(Developpeur developpeur, String unePriorite)
    {
        int nbTaches=0;
        for (Projet projet : lesProjets){
            for (Tache tache : projet.getLesTaches()){
                if(tache.getLeDeveloppeur()==developpeur && tache.getPrioriteTache().equals(unePriorite)){
                    nbTaches+=1;
                }
            }
        }
        return 0;
    }

}
