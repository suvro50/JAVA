package Solve_Question;
class InvalidDimensionException extends Exception{
    public InvalidDimensionException(){
        super("Invalid Dimension");
    }
}

abstract class Shape{
    abstract double calculateArea() throws InvalidDimensionException;
}
interface Drawable{
    void draw() throws InvalidDimensionException;
}

class Circle extends Shape implements Drawable{
    double radius;
    public Circle(double radius){
        this.radius=radius;
    }
    @Override
    double calculateArea() throws InvalidDimensionException{
        if(radius<0){
            throw new InvalidDimensionException();
        }else{
        return Math.PI*radius*radius;
        }
    }
    public void draw(){
        System.out.println("Drawing Circle");
    }
}
public class Third_3_Question {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        try {
            System.out.println(circle.calculateArea());
        }catch (InvalidDimensionException e){
            System.out.println(e.getMessage());
        }
    }
}
