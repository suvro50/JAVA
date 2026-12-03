import java.security.PublicKey;

interface A{
    // interface variable by default set public ,final and static
     String name="suvro";
    int age=20;
    void real();
}
abstract class B implements A{
    public abstract void animalSound();
     public abstract void animalEat();
    public void sleep() {
        System.out.println("Zzzzzz");
    }

}
class Coll extends B{
    public void real(){
        System.out.println("Real");
    }
    public void animalSound(){
    }
    public void animalEat(){

    }
}


public class interface_variable {
    public static void main(String[] args) {
        System.out.println(B.name+" "+B.age);
        try {
            Coll cy = new Coll();
            cy.real();
        }catch (NoClassDefFoundError e){
            System.out.println(e.getMessage());
        }

    }
}
