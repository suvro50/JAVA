package Solve_Question;
class RediusException extends Exception{
    public RediusException(){
        super("Please input positive number for redius.");
    }
}
abstract class shape {
    abstract double calculate_Area()throws RediusException;

}

class circle extends shape {
    double radius;
    public circle(double radius){
        this.radius = radius;
    }
    double calculate_Area() throws RediusException {
        if(radius<0){
            throw new RediusException();
        }else{
            return Math.PI*radius*radius;
        }
    }
}
class rectangle extends shape {
    double length;
    double width;
    public rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }
    double calculate_Area(){
        return length*width;
    }
}

public class Fifth_5_Question {
    public static void main(String[] args){
        shape[] sp=new shape[4];
        sp[0]=new circle(5);
        sp[1]=new rectangle(20,12);
        sp[2]=new circle(-10);
        sp[3]=new rectangle(10,20);
        for(int i=0;i< sp.length;i++){
            try{
                System.out.println(sp[i].calculate_Area());
            }catch (RediusException e){
                System.out.println(e.getMessage());
            }
        }
    }
}