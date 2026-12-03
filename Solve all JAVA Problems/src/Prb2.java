class Address{
    public String city;
    public int postcode;
}
class Person{
    private String name;
    private int age;
    private Address address;
    Person(){
        name="Suvro";
        age=20;
        address=new Address();
        address.postcode=1200;
        address.city="Dhaka";
    }
}
public class Prb2 {
    public static void main(String[] args) {

    }
}