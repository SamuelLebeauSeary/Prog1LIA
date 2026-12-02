import java.util.*;

public class Platformer extends Game
{
    int levels;
    public Platformer(String title, int ageRating, int levels){
        super(title,ageRating);
        this.levels = levels;
    }
    public void printDetails(){
        System.out.println(title + ": " + levels + " rated " + ageRating + "+");
    }
}