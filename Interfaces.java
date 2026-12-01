public class Interfaces {

    public static void main(String[] args) {
        Car toyota = new Car();
        System.out.println(Features.year);
        toyota.run();
    }
}

class Car implements Features {

    @Override 
    public void run() {
       System.out.println("Cars run on 4 wheels"); 
    }
}

interface Features {

    // All attributes are implicitly public, static, final
    public static final int year = 2026;

    // All methods inside an interface are public and abstract
    public abstract void run();
}
