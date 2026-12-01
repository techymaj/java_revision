public class Counter {
    static int count = 0; // it will create one copy in memory

    Counter() {
        count++; // count = count + 1
    }

    public static void main(String[] args) {
        new Counter(); // 1
        new Counter(); // 1
        Counter c = new Counter(); // 3
        System.out.println(c.count); // 3
    }
}
