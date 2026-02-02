/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ftes;

/**
 *
 * @author ADMIN
 */
public class Product {
    String id;
    String name;
    double price;
    double discount;

    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }
    
    public double getFinalPrice() {
        return this.price - (this.price * this.discount / 100);
    }
    
    public static void storeInfo() {
        System.out.println("Cua hang FunnyCode - FPT University");
    }
}
