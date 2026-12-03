package OOPs;
class Car {
    String brand;
     String colour;
     String model;

     Car(String brand, String colour, String model) {
        this.brand = brand;
        this.colour = colour;
        this.model = model;
    }

    void info() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Colour: " + colour);
        System.out.println("Car model: " + model);
    }

    void speed() {
        System.out.println(this.model+" speed is: 400km/h");
    }
}

 class Car_class {
     public  static void  main(String[] args) {
        Car c1 = new Car("Lamborghini", "Red", "Sink FKP");
        c1.info();
        c1.speed();
    }
}
