
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Address {
    String building_number, area, city;
    int zip_code;
    Address(String building_number, String area, String city, int zip_code) {
        this.building_number = building_number;
        this.area = area;
        this.city = city;
        this.zip_code = zip_code;
    }
    int getZip_code() {
        return zip_code;
    }
    public void display() {
        System.out.println("Building: " + building_number + ", Area: " + area + ", City: " + city + ", Zip: " + zip_code);
    }
}

//class sorting implements Comparator<Address>{
//    public int compare(Address i,Address j){
//        if(i.zip_code>j.zip_code){
//            return 1;
//        }else return -1;
//    }
//}

public class Project_2 {
    public static void main(String[] args) {
        ArrayList<Address> list = new ArrayList<>();
        list.add(new Address("19/A", "Dhanmondi", "Dhaka", 1209));
        list.add(new Address("2/A", "Tejgaon", "Dhaka", 1215));
        list.add(new Address("65","Nirala","Khulna",9100));
        System.out.println("Before adding Elements: ");
        for(Address s:list){
            s.display();
        }

        System.out.println("After adding elements: ");
        list.add(1,new Address("215","Aamtola","Barishal",600));
        list.set(2,new Address("36","Gulshan","Dhaka",1212));
        for(Address s:list){
            s.display();
        }
        System.out.println("after remove index 2");
        list.remove(2);
        for(Address s:list){
            s.display();

            System.out.println("After sorting by zip_code");

            Comparator<Address> print=new Comparator<>(){
                public int compare(Address i,Address j){
                    if(i.zip_code>j.zip_code){
                        return  1;
                    }else return -1;
                }
            };
            list.sort(print);
           for(Address t: list){
               t.display();
           }
        }
    }
}
