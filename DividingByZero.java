public class DividingByZero {
    
    public static void main(String[] args) {
        try {
            divide(3, 0);
        } catch (Exception ae) {
            System.out.println("You cannot divide by zero!");
        }
    }

    public static void divide(int x, int y) {
        int result = x / y;
        System.out.println(result);
    }
}
