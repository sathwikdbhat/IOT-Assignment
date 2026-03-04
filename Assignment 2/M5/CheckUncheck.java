import java.io.*;

public class CheckUncheck {
    public static void main(String[] args) {
        try {
            int result = 10 / 0; 
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
        try {
            readFile("test.txt");
        } catch (IOException e) {
            System.out.println("File not found or unreadable.");
        }
    }

    static void readFile(String fileName) throws IOException {
        FileReader file = new FileReader(fileName);
        BufferedReader fileInput = new BufferedReader(file);
        fileInput.close();
    }
}