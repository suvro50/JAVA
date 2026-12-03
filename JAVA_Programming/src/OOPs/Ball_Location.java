package OOPs;
class Ball{
    int x, y;
   public  Ball(int x, int y){
        this.x = x;
        this.y = y;
    }
    void Right(){
        this.x = this.x + 1;
    }
    void Left(){
        this.x = this.x - 1;
    }
    void Up(){
        this.y = this.y + 1;
    }
    void Down(){
        this.y = this.y - 1;
    }
}
public class Ball_Location {
    public static void main(String[] args) {
        Ball B1 = new Ball(10, 12);
        System.out.println(B1.x + " " + B1.y);
        B1.Right();
        System.out.println("Right: "+B1.x + " " + B1.y);//x=11,y=10
        B1.Left();
        System.out.println("Left: "+B1.x+" "+B1.y); //x=10,y=10
        B1.Up();
        System.out.println("Up: "+B1.x+" "+B1.y); //x=11,y=11;
        B1.Down();
        System.out.println("Down: "+B1.x+" "+B1.y); //x=11,y=10;

    }
}