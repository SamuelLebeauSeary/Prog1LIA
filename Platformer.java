import java.util.*;

public class Platformer extends Game
{
    int levels;
    public Platformer(String title, int ageRating, int levels, int rating, String platformInput){
        super(title, ageRating, rating, platformInput);
        this.levels = levels;
    }
    public static void printDetails(){
        System.out.println(title + ": rated " + rating + " for ages " + ageRating + "+");
    }
}