import java.util.ArrayList;
import java.util.*;
public class GameLibrary
{
    private HashSet<Game> gameList = new HashSet<>();;
    public static ArrayList<String> log = new ArrayList<>();
    public static HashMap<String, Integer> top = new HashMap<>();
    public GameLibrary(){
        //constructor not needed
    }
    public void gameLog(){
        System.out.println("Gamelog: " + log);
    }
    public static void topGames(){
        HashMap<String, Integer> temp = new HashMap<>(top);
        while (!temp.isEmpty()) {
            String highestKey = ""; 
            int highestValue = -1;
            for (String key : temp.keySet()) {
                int value = temp.get(key);
                if (value > highestValue) {
                    highestValue = value;
                    highestKey = key;
                }
            }
            System.out.println(highestKey + ": " + highestValue);
            temp.remove(highestKey);
        }
    }
}