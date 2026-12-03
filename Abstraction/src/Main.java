abstract class Car{
    abstract void Drive();
    abstract void Speed();

     void Model(){
         System.out.println("Supra..");
    }
}
 class Lambo extends Car{
     void Drive(){
         System.out.println("Drive");
     }
     void Speed(){

     }
}
class Farari extends Lambo{
    @Override
    void Drive() {
        System.out.println("Drive Lambo");
    }

    @Override
    void Model() {
        super.Model();
    }

    @Override
    void Speed() {
        System.out.println("Farari speed is 400+km/h..");
    }
}
public class Main {
    public static void main(String[] args) {
//        Farari f=new Farari();
//        f.Speed();
        Car l=new Lambo();
        l.Model();
        l.Drive();
        //l=new Farari();
        //l.Speed();
    }
}