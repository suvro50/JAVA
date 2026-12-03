class BookingFullException extends Exception{
    public BookingFullException(){
        super("[BookingFullException !]");
    }
}

abstract class Flight{
    abstract void checkAvailability() throws BookingFullException;
}
interface Bookable{
    void bookTicket() throws BookingFullException;
}

class DomesticFlight extends Flight implements Bookable{
    boolean ticket_availability;
    public DomesticFlight(boolean ticket_availability){
        this.ticket_availability = ticket_availability;
    }
    void checkAvailability() throws BookingFullException{
        if(!ticket_availability){
            throw new BookingFullException();
        }else{
            System.out.println("Succesfully check availability");
        }
    }
    public void bookTicket(){

    }
}
public class Airline_Reservation_System {
    public static void main(String[] args) {
        DomesticFlight f=new DomesticFlight(false);
        try{
            f.checkAvailability();
        }catch (BookingFullException e){
            System.out.println(e.getMessage());
        }
    }
}