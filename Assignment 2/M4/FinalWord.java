final class SecuritySystem {
    final int MAX_ATTEMPTS = 3;
    final void displayStatus() {
        System.out.println("System is Secure. Max login attempts: " + MAX_ATTEMPTS);
    }
}
public class FinalWord {
    public static void main(String[] args) {
        SecuritySystem sys = new SecuritySystem();
        sys.displayStatus();
    }
}