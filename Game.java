import java.util.*;
import java.util.HashSet;

public class Game
{
    public String title;
    public int ageRating;
    public HashSet<String> platform = new HashSet<>();
    public int rating;
    public Game(String title, int ageRating, int rating, String platformInput){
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
        String input = platformInput.toLowerCase();
        if (input.contains("pc")){
            platform.add("PC");
        }else if (input.contains("console")){
            platform.add("Console");
        }else if (input.contains("pc and console")){
            platform.add("PC");
            platform.add("Console");
        }else{
            System.out.println("Error : platform must include PC, Console, or PC and Console");
        }
    }
    public void printDetails(){
        String platformText = "";
        if (platform.contains("PC") && platform.contains("Console")){
            platformText = "PC and Console";
        }else if (platform.contains("PC")){
            platformText = "PC";
        }else if (platform.contains("Console")){
            platformText = "Console";
        }else {
            platformText = "Unknown platform";
        }
        System.out.println(title + ": rated " + rating + " for ages " + ageRating + " Can be played on:" + platformText);
    }
}