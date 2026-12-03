import java.util.ArrayList;
import java.util.Collections;

public class Array_List {
    public static void main(String[] args) {
        ArrayList<String> food=new ArrayList<String>();
        food.add("Burger");
        food.add("Pizza");
        food.add("Hot_Dog");

        food.set(1,"Susi");
        Collections.reverse(food);

        //food.clear();  //clear all item

        for(int i=0;i<food.size();i++){
            System.out.println(food.get(i));
        }
    }
}
