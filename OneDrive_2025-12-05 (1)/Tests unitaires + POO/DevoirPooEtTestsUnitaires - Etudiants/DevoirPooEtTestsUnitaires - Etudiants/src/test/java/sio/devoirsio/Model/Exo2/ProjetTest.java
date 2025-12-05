package sio.devoirsio.Model.Exo2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ProjetTest {

    Projet projet1;
    Developpeur developpeur1;
    Developpeur developpeur2;
    Tache tache1;Tache tache2;Tache tache3;Tache tache4;Tache tache5;
    @BeforeEach
    void setUp()
    {
        projet1 = new Projet(1,"Projet SLAM");

        developpeur1 = new Developpeur(1,"Enzo");
        developpeur2 = new Developpeur(2,"Noa");

        tache1 = new Tache(1,"Finir la feuille CSS","Faible",false,developpeur1);
        tache2 = new Tache(2,"Finir la page index.php","Urgente",false,developpeur1);
        tache3 = new Tache(3,"Modifier la BDD","Urgente",true,developpeur1);
        tache4 = new Tache(4,"Configurer DNS","Urgente",false,developpeur2);
        tache5 = new Tache(5,"Configurer DHCP","Moyenne",false,developpeur2);

        projet1.ajouterUneTache(tache1);projet1.ajouterUneTache(tache2);projet1.ajouterUneTache(tache3);
    }

    @Test
    void projetTermine()
    {
        // Cas n°1 : le projet 1 n'est pas terminé
        boolean result =projet1.projetTermine();
        assertEquals(false, result);

        // Cas n°2 : le projet 1 est terminé
        // Modifier les tâches 1 et 2 afin qu'elles soient terminées
        tache1.setEstTerminee(true);
        tache2.setEstTerminee(true);

        boolean result2 =projet1.projetTermine();
        assertEquals(true, result2);

    }

    @Test
    void avancementProjet()
    {
        //Cas n°1 : 33.33% pour le projet 1
        double result =projet1.avancementProjet();
        assertEquals(33.33, result);

        //Cas n°2 : 66.67% pour le projet 1
        // Modifier la tâche 1 pour qu'elle soit terminée
        tache1.setEstTerminee(true);
        double result2 =projet1.avancementProjet();
        assertEquals(66.67, result2);

        //Cas n°3 : 100% pour le projet 1
        // Modifier la tâche 2 pour qu'elle soit terminée
        tache2.setEstTerminee(true);
        double result3 =projet1.avancementProjet();
        assertEquals(100, result3);

    }
}