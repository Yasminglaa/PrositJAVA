public class Main {
    public static void main(String[] args) {

        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 15);
        Departement d2 = new Departement(2, "RH", 8);
        Departement d3 = new Departement(3, "Finance", 12);
        Departement d4 = new Departement(4, "Informatique", 20); // même nom, id différent

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);
        gestion.ajouterDepartement(d4);
        gestion.ajouterDepartement(d1); // doublon → refusé

        System.out.println("\nAffichage");
        gestion.afficherDepartements();

        System.out.println("\nRecherche par nom");
        System.out.println("RH existe ? " + gestion.rechercherDepartement("RH"));
        System.out.println("Marketing existe ? " + gestion.rechercherDepartement("Marketing"));

        System.out.println("\nRecherche par objet");
        System.out.println("d2 existe ? " + gestion.rechercherDepartement(d2));

        System.out.println("\nSuppression");
        gestion.supprimerDepartement(d2);
        gestion.afficherDepartements();

        System.out.println();
        gestion.trierDepartementsParId();

        System.out.println();
        gestion.trierDepartementsParNomEtNombreEmployes();
    }
}