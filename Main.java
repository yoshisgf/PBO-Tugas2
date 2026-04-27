/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;

/**
 *
 * @author USER
 */
public class Main {
    public static void main(String[] args) {
        Music song1 = new Music();
        Music song2 = new Music("Here I Stand", "Treasure", 229);
        
        System.out.println("=== Song 1 ===");
        song1.displayInfo();
        System.out.println(song1.getStatus());
        
        System.out.println();
        
        System.out.println("=== Song 2 ===");
        song2.displayInfo();
        System.out.println(song2.getStatus());
    }
    
}