import java.util.*;
import java.util.HashSet;
public class Game
{
    public static String title;
    public static int ageRating;
    public static HashSet<String> platform = new HashSet<>();
    public static int rating;
    public static String platformText;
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
           GameLibrary.top.put(title, rating);
        }
        String input = platformInput.toLowerCase();
        if (input.contains("pc")){
            platform.add("PC");
        }
        if (input.contains("console")){
            platform.add("Console");
        }
        if (platform.isEmpty()){
            System.out.println("Error : platform must include PC, Console, or PC and Console");
        }
    }
    public static void printDetails(){
        if (platform.contains("PC") && platform.contains("Console")){
            platformText = "PC and Console";
        }else if (platform.contains("PC")){
            platformText = "PC";
        }else if (platform.contains("Console")){
            platformText = "Console";
        }else{
            platformText = "Unknown platform";
        }
        System.out.println(title + ": rated " + rating + " for ages " + ageRating + ". Can be played on:" + platformText);
    }
    public static void gameRun(){
        System.out.println(title + " is running");
        GameLibrary.log.add(title);
    }
}