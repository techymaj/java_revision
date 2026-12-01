public class Lamp {
    Boolean on; // null

    void switchOn() {
        on = true;
    }

    public static void main(String[] args) {

        Lamp lp = new Lamp();
        System.out.print(lp.on + " "); // null 
        lp.switchOn(); // on = true
        System.out.println(lp.on); // true
        // null true
    }
}

