package org.esprit;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProductManagement pm = new ProductManagement();

        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Clavier", 49.99));
        products.add(new Product(1, "Souris", 29.99));
        products.add(new Product(2, "Écran", 199.99));

        System.out.println("=== Tous les produits ===");
        pm.displayProducts(products, System.out::println);

        // displayProductsByFilter (prix > 40)
        System.out.println("\n=== Prix > 40 ===");
        pm.displayProductsByFilter(products, p -> p.getPrix() > 40, System.out::println);

        System.out.println("\n=== Noms ===");
        System.out.println(pm.returnProductsNames(products, Product::getNom));

        System.out.println("\n=== Nouveau produit ===");
        Product p = pm.createProduct(() -> new Product(4, "Casque", 89.99));
        System.out.println(p);

        System.out.println("\n=== Triés par ID ===");
        pm.sortProductsById(products, Comparator.comparingInt(Product::getId))
                .forEach(System.out::println);

        System.out.println("\n=== Stream - noms en majuscules ===");
        pm.convertToStream(products)
                .map(prod -> prod.getNom().toUpperCase())
                .forEach(System.out::println);
    }
}