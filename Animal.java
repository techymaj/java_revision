public class Animal {
    public static void main(String[] args) {
        Dog rex = new Dog(); 
        
        // UPCASTING. Dog -> Animal
        Animal zuri = new Dog(); 

        // Upcasting. Dog -> Animal
        Animal animal = rex; 

        // Downcasting. Animal -> Dog
        Dog simba = (Dog) animal; 
    }
}

class Dog extends Animal {} // is-a
