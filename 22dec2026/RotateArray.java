import java.util.*;

public class RotateArray {
    public static void main(String[] args) {

        Integer arr[] = {10, 20, 30, 40, 50, 60};
        int k = 2;

        k = k % arr.length;

        List<Integer> list = Arrays.asList(arr);

        Collections.reverse(list.subList(0, k));

        Collections.reverse(list.subList(k, arr.length));

        Collections.reverse(list);

        System.out.println("Updated Shelf: " + list);
    }
}