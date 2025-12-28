package edu.icet.ecom;

import edu.icet.ecom.model.Product;

public class Main {
    public static void main(String[] args) {
        Product product = new Product("Yogurt", "Diary", 70.0);
        System.out.println(product);

        edu.icet.ecom.model.Product productC = new edu.icet.ecom.model.Product();
        productC.setName("Banana");
        productC.setDescription("Fruit");
        productC.setPrice(250.0);
        System.out.println(productC);
    }
}