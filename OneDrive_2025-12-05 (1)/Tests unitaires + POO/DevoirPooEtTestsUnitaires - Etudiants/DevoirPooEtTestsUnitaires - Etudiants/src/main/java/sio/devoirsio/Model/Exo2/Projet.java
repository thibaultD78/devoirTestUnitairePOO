package sio.devoirsio.Model.Exo2;

import java.util.ArrayList;

public class Projet
{
    private int idProjet;
    private String nomProjet;
    private ArrayList<Tache> lesTaches;

    public Projet(int idProjet, String nomProjet) {
        this.idProjet = idProjet;
        this.nomProjet = nomProjet;
        this.lesTaches = new ArrayList<>();
    }

    public ArrayList<Tache> getLesTaches() {
        return lesTaches;
    }

    public void ajouterUneTache(Tache tache)
    {
        lesTaches.add(tache);
    }

    // Cette méthode permet de savoir si le projet est terminé ou pas
    // Un projet est terminé si toutes ses tâches sont terminées
    public boolean projetTermine()
    {
        int tachesTermine=0;
        for (Tache tache : lesTaches){
            if (!tache.isEstTerminee()){
                tachesTermine+=1;
            }
        }
        if (tachesTermine==0){
            return true;
        }
        else {
            return false;
        }
    }

    // Cette méthode permet de déterminer le taux (en pourcentage)
    // d'avancement du projet.
    // Pour le calculer on détermine le nombre de tâches terminées
    // par rapport au nombre de tâches total
    // Le pourcentage sera arrondi à 2 chiffres après la virgule
    public double avancementProjet()
    {
        int tachesTermine=0;
        int nbTaches=0;
        for (Tache tache : lesTaches){
            nbTaches+=1;
            if (!tache.isEstTerminee()){
                tachesTermine+=1;
            }
        }
        return (double) nbTaches /tachesTermine;
    }
}
