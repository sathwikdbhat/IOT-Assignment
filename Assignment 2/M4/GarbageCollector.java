public class GarbageCollector {
    @Override
    protected void finalize() {
        System.out.println("Garbage Collector has cleared an object");
    }
    public static void main(String[] args) {
        GarbageCollector obj1 = new GarbageCollector();
        GarbageCollector obj2 = new GarbageCollector();
        obj1 = null;
        obj2 = null;
        System.out.println("Requesting JVM to run Garbage Collector...");
        System.gc();
    }
}