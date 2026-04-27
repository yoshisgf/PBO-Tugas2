/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;

/**
 *
 * @author USER
 */
public class Music {
    String title;
    String artist;
    int duration;
    
    public Music() {
        this.title = "Yamai";
        this.artist = "Treasure";
        this.duration = 204;
    }
    
    public Music(String title, String artist, int duration) {
            this.title = title;
            this.artist = artist;
            this.duration = duration;
        }   
    
    public void displayInfo() {
        System.out.println("Now Playing: "+ title + " by " + artist);
    }
    
    public String getStatus() {
        return "Status: Playing " + title + "["+duration+"]sec";
    }
}