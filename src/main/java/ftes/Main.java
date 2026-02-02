/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ftes;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhap ma san pham: ");
        String id = sc.nextLine();
        System.out.print("Nhap ten san pham: ");
        String name = sc.nextLine();
        System.out.print("Nhap gia goc: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap % giam gia: ");
        double discount = Double.parseDouble(sc.nextLine());
        
        Product p = new Product(id, name, price, discount);
        
        System.out.println("-- Thong tin san pham --");
        
        System.out.println("Ma: " + p.id);
        System.out.println("Ten: " + p.name);
        System.out.printf("Gia goc: %.0f%n", p.price);
        System.out.printf("Giam gia: %.0f%%%n", p.discount);
        System.out.printf("Gia sau giam: %.1f%n", p.getFinalPrice());
        Product.storeInfo();
    }
}
