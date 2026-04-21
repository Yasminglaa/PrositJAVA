import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {

    private HashSet<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        if (!departements.add(d)) {
            System.out.println("Département déjà existant : " + d.getNomDepartement());
        } else {
            System.out.println("Département ajouté : " + d.getNomDepartement());
        }
    }
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement dep) {
        return departements.contains(dep);
    }

    @Override
    public void supprimerDepartement(Departement dep) {
        if (departements.remove(dep)) {
            System.out.println("Département supprimé : " + dep.getNomDepartement());
        } else {
            System.out.println("Département introuvable.");
        }
    }

    @Override
    public void afficherDepartements() {
        if (departements.isEmpty()) {
            System.out.println("Aucun département.");
            return;
        }
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParId() {
        List<Departement> liste = new ArrayList<>(departements);
        liste.sort(Comparator.comparingInt(Departement::getId));
        System.out.println("Triés par ID");
        for (Departement d : liste) System.out.println(d);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> liste = new ArrayList<>(departements);
        liste.sort(Comparator.comparing(Departement::getNomDepartement)
                .thenComparingInt(Departement::getNombreEmployes));
        System.out.println("Triés par Nom puis NombreEmployés");
        for (Departement d : liste) System.out.println(d);
    }
}