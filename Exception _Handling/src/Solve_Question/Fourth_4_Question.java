package Solve_Question;
class DeliveryException extends Exception{
    public DeliveryException(){
        super("Address is null");
    }
}
interface Deliverable{
    void deliver() throws DeliveryException;
}

abstract class Order{
    int orderID;
    abstract void processOrder() throws DeliveryException;
}

class FoodOrder extends Order implements Deliverable{
    String deliveryAddress;
    public FoodOrder(String deliveryAddress,int orderID){
        this.deliveryAddress = deliveryAddress;
        this.orderID = orderID;
    }

    public void deliver()throws DeliveryException{
        if(deliveryAddress==null || deliveryAddress.isEmpty()){
            throw new DeliveryException();
        }else {
            System.out.println("Order conform");
        }
    }

    void processOrder() {
        System.out.println("DeliveryAddress: " + deliveryAddress);
        System.out.println("Order ID: " + orderID);
        System.out.println("Processing Order");
    }
}
public class Fourth_4_Question {
    public static void main(String[] args){
        FoodOrder ft=new FoodOrder("",456);
        try{
            ft.deliver();
            ft.processOrder();
        }catch (DeliveryException e){
            System.out.println(e.getMessage());
        }
    }
}
