package zoo;
public class ZooManagement {

    public static void main(String[] args) {

        Zoo myZoo = new Zoo("Zoo de Tunis", "Tunis");

        System.out.println("TEST DES EXCEPTIONS");
        System.out.println();
        Animal lion = new Animal("Felin", "Simba", 5, true);
        try {
            myZoo.addAnimal(lion);
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (ZooFullException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        }

        System.out.println();
        Animal tigre = new Animal("Felin", "Tigre", -3, true);
        try {
            myZoo.addAnimal(tigre);
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (ZooFullException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        }

        System.out.println();
        Animal elephant = new Animal("Elephantide", "Dumbo", 10, true);
        Animal aigle = new Animal("Rapace", "Aigle", 3, false);
        Animal girafe = new Animal("Giraffide", "Zarafa", 7, true);
        Animal zebre = new Animal("Equide", "Zebre", 4, true);

        try {
            myZoo.addAnimal(elephant);
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (ZooFullException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        }

        System.out.println();

        try {
            myZoo.addAnimal(aigle);
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (ZooFullException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        }

        System.out.println();

        try {
            myZoo.addAnimal(girafe);
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (ZooFullException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        }

        System.out.println();

        try {
            myZoo.addAnimal(zebre);
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (ZooFullException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        } catch (InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Nombre d'animaux : " + myZoo.getNbrAnimals());
        }

        System.out.println();
        myZoo.displayAnimals();
    }
}