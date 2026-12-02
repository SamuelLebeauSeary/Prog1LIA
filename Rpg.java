import java.util.*;

public class Rpg extends Game
{
    int quests;
    public Rpg(String title, int ageRating, int quests, int rating){
        super(title, ageRating, rating);
        this.quests = quests;
    }
    public void printDetails(){
        System.out.println(title + ": rated " + rating + " for ages " + ageRating + "+");
    }
}