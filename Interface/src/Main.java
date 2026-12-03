interface Car{
    //we can defind body with default, private , static
     void name();//auto set public and Abstrace
}

interface Supra{
    void speed();
    // void need();
}

interface Bulid extends Car,Supra{
    void Model();
}
abstract class hi implements Car{
    public abstract void name();
}
class Test implements Bulid{
    @Override
    public void name() {
        System.out.println("Car is going");
    }
    @Override
    public void speed(){
        System.out.println("speed 400km/h");
    }

    @Override
    public void Model() {
        System.out.println("Frt4..");
    }

}

public class Main {
    public static void main(String[] args) {
        Test t=new Test();
        t.name();
        t.Model();
        t.speed();
    }
}