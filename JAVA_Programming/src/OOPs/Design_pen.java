package OOPs;
class Pen{
    String colour;
    String type;
    public Pen(String colour,String type) {
        this.colour = colour;
        this.type=type;
    }
}

public class Design_pen {
    public static void main(String[] args){
        Pen p1=new Pen("Red","gall");
        System.out.println(p1.colour+p1.type);
    }
}