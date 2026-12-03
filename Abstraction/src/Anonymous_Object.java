class A{
    A name(){
        System.out.println("suvro");
       return this;
    }
    void id(){
        System.out.println("0837");
    }
    double sell(int x, int y){
        return Math.pow(x,y);
    }
//    void name(){
//        System.out.println("My name is suvrojit..");
//    }
//    void id(){
//        System.out.println("03455");
//    }
}
public class Anonymous_Object {
    public static void main(String[] args) {
        new A().name().id();
        System.out.println(new A().sell(4,2));
    }
}
