import java.util.*;
import java.util.HashSet;

public class Game
{
    public String title;
    public int ageRating;
    public HashSet<String> platform = new HashSet<>();
    public int rating;
    
    public Game(String title, int ageRating){
        this.title = title;
        this.ageRating = ageRating;
    }
    public void printDetails(){
        System.out.println(title + ": rated " + ageRating + "+");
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
