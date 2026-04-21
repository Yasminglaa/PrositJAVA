public interface IDepartement<T> {

    void ajouterDepartement(T t);

    boolean rechercherDepartement(T t);  // garde seulement celle-là

    void supprimerDepartement(T t);

    void afficherDepartements();

    void trierDepartementsParId();

    void trierDepartementsParNomEtNombreEmployes();
}