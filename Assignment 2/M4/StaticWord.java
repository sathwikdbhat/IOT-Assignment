class Counter {
    static int count = 0;
    int id;

    Counter() {
        count++;
        id = count;
    }
    static void displayTotal() {
        System.out.println("Total objects created: " + count);
    }

    void showId() {
        System.out.println("Object ID: " + id);
    }
}

public class StaticWord {
    public static void main(String[] args) {
        Counter.displayTotal(); 
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        
        c1.showId();
        c2.showId();
        c3.showId();
        Counter.displayTotal();
    }
}