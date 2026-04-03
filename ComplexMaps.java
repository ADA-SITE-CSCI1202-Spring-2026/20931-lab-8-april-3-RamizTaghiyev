import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ComplexMaps {


    private static Map<String, List<String>> friendsMap = new HashMap<>();

    public static void main(String[] args) {
        
        System.out.println("--- friends ---");
        addFriendship("Ali", "A");
        addFriendship("Ali", "AA");
        addFriendship("Ali", "AAA");
        
        printMap();

        System.out.println("\n--- Removing a Friendship ---");
        removeFriendship("Ali", "A");
        
        printMap();
    }

    public static void addFriendship(String person1, String person2) {
        friendsMap.putIfAbsent(person1, new ArrayList<>());
        friendsMap.putIfAbsent(person2, new ArrayList<>());

        if (!friendsMap.get(person1).contains(person2)) {
            friendsMap.get(person1).add(person2);
        }

        if (!friendsMap.get(person2).contains(person1)) {
            friendsMap.get(person2).add(person1);
        }
    }


    public static void removeFriendship(String person1, String person2) {
        if (friendsMap.containsKey(person1)) {
            friendsMap.get(person1).remove(person2);
        }

        if (friendsMap.containsKey(person2)) {
            friendsMap.get(person2).remove(person1);
        }
    }

    public static void printMap() {
        for (Map.Entry<String, List<String>> entry : friendsMap.entrySet()) {
            System.out.println(entry.getKey() + "'s friends: " + entry.getValue());
        }
    }
}