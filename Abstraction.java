public class Abstraction {
    
    public static void main(String[] args) {
        Toyota landCruiser = new Toyota();
        // Car vitz = new Car(); error: Car is abstract; cannot be instantiated
        // vitz.run();
        landCruiser.run();
    }
}


// abstract = concept/idea
abstract class Car {

    abstract void run(); // all we know is a car runs
}

class Toyota extends Car {

    @Override 
    void run() {
        System.out.println("Toyotas run with V8 engines");
    }
}

