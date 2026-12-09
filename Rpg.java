import java.util.*;

public class Rpg extends Game
{
    int quests;
    public Rpg(String title, int ageRating, int quests, int rating, String platformInput){
        super(title, ageRating, rating, platformInput);
        this.quests = quests;
    }
    public static void printDetails(){
        System.out.println(title + ": rated " + rating + " for ages " + ageRating + "+");
    }
}