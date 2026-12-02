import java.util.*;
import java.util.HashSet;

public class Game
{
    public String title;
    public int ageRating;
    public HashSet<String> platform = new HashSet<>();
    public int rating;
    public Game(String title, int ageRating, int rating){
        this.title = title;
        if (ageRating < 0){
            System.out.println("Error: ageRating cannot be lower than 0");
        }
        else{
           this.ageRating = ageRating; 
        }
        if (rating < 0 || rating > 10){
            System.out.println("Error: rating cannot be lower than 0 or greater than 10");
        }
        else{
           this.rating = rating; 
        }
    }
    public void printDetails(){
        System.out.println(title + ": rated " + rating + " for ages " + ageRating + "+");
    }
    //raf's work
    public void gameStart(){
        
    }
    public void genre(){
        
    }
    public void platform(){
        
    }
    public void ageRating(){
        
    }
    public void pov(){
        
    }
    public void dimension(){
        
    }
}