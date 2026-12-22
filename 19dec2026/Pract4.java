import java.util.*;

public class Pract4 {
    public static void main(String[] args) {

        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < tags.length; i++) {
            map.put(tags[i], map.getOrDefault(tags[i], 0) + 1);
        }

        for (int i = 0; i < tags.length; i++) {

            if (map.containsKey(tags[i])) {
                System.out.println(tags[i] + " -> " + map.get(tags[i]) + " player");
                map.remove(tags[i]);
            }
        }
    }
} 