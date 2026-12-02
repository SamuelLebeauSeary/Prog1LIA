import java.util.*;

public class Rpg extends Game
{
    int quests;
    public Rpg(String title, int ageRating, int quests){
        super(title,ageRating);
        this.quests = quests;
    }
}