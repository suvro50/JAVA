package OOPs;
class Customer{
    static int numberOFcustomer=0;
    String name;
    private String phone_number;
    private int age;
    boolean membershipStatus;
    Customer(String name,String phone_number,int age,boolean membershipStatus) {
        this.name = name;
        this.phone_number = phone_number;
        this.age = age;
        this.membershipStatus = membershipStatus;
        numberOFcustomer++;
    }
    Customer(String name,String phone_number,int age){
       this(name,phone_number,age,false);
        numberOFcustomer++;
    }
    void applyForMembership(){
       this.membershipStatus=true;
    }
    String get_num() {
       return phone_number;
    }
    void set_num(String phone_number){
        this.phone_number=phone_number;
    }
    int get_age(){
        return age;
    }
    void set_age(int age){
        this.age=age;
    }
  // valueableCustomer info
    public static int valueableCustomer(Customer[] customer){
        int count=0;
        for (int i=0;i<customer.length;i++) {
            if (customer[i].membershipStatus) {
                count++;
            }
        }
        return count;
    }
}
public class Customer_Membership{
    public static void main(String[] args) {
        Customer customer1=new Customer("Suvrojit","1245",20,false);
        Customer customer2=new Customer("Sudipto","3984",16,true);
        Customer customer3=new Customer("Dip","8683",18,true);

        Customer[] C={customer1,customer2,customer3};
        System.out.println("Number of Customers: "+Customer.numberOFcustomer);
                              // We use ststic key word, for this reasone we didn't need objects name.
        System.out.println("Number of Valuable customers : "+ Customer.valueableCustomer(C));
    }
}