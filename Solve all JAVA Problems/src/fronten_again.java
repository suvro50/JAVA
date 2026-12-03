import java.util.*;
public class fronten_again {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        System.out.println("List: " + list);

        Collections.sort(list);
        System.out.println("Sorted List: " + list);
    }
}
