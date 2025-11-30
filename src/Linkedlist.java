/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author pande
 */
import java.util.LinkedList;
public class Linkedlist {
public static void main (String[] args){
    LinkedList<String> brands = new LinkedList<String>();
    brands.add("caliber");
    brands.add("Goldstar");
    brands.add("faithworks");
    brands.add("dulla");
    System.out.println("Brands:" + brands);
    brands.addFirst("zara");
    System.out.println("");
    brands.set(0,"caliber");
    System.out.println("First brand in arraylist :" + brands.get(0));
    brands.remove(2);
    System.out.println("Brands :"+ brands);
    System.out.println("Total Brands:" + brands.size());
    
}
    
}
