import java.util.*;

public class Platformer extends Game
{
    int levels;
    public Platformer(String title, int ageRating, int levels, int rating){
        super(title, ageRating, rating);
        this.levels = levels;
    }
    public void printDetails(){
        System.out.println(title + ": rated " + rating + " for ages " + ageRating + "+");
    }
}