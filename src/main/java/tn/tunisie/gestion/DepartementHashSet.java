
package tn.tunisie.gestion;

import java.util.HashSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;

public class DepartementHashSet implements IDepartement<Departement> {

    // Création du HashSet
    HashSet<Departement> departements = new HashSet<>();

    // Ajouter un département
    @Override
    public void ajouterDepartement(Departement d) {
        departements.add(d);
    }

    // Rechercher par nom
    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    // Rechercher par objet
    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    // Supprimer un département
    @Override
    public void supprimerDepartement(Departement d) {
        departements.remove(d);
    }

    // Afficher les départements
    @Override
    public void afficherDepartements() {
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    // Trier par ID
    @Override
    public void trierDepartementsParId() {
        ArrayList<Departement> liste = new ArrayList<>(departements);

        Collections.sort(liste, Comparator.comparingInt(Departement::getId));

        for (Departement d : liste) {
            System.out.println(d);
        }
    }

    // Trier par nom et nombre d'employés
    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        ArrayList<Departement> liste = new ArrayList<>(departements);

        Comparator<Departement> c =
                Comparator.comparing(Departement::getNomDepartement)
                        .thenComparingInt(Departement::getNombreEmployes);

        Collections.sort(liste, c);

        for (Departement d : liste) {
            System.out.println(d);
        }
    }
}
