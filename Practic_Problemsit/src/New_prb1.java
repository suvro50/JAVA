class Vehicle {
    String name;
    int id;
    double price;
    Vehicle(String name,int id,double price){
        this.name=name;
        this.id=id;
        this.price=price;
    }
    void printde(){
        double s=this.id+this.price;
        System.out.println(s);
    }
public String toString(){
        return "name: "+name+" Id: "+id;
}
    @Override
    public int hashCode(){
        return super.hashCode();
    }
}
public class New_prb1 {
    public static void main(String[] args) {
        Vehicle v=new Vehicle("Suvro",4,5);
        System.out.println(v.toString());
        System.out.println(v.hashCode());
    }
}