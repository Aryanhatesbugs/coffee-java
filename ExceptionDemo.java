package coffee;
import java.io.*;
import java.nio.file.*;

public class ExceptionDemo {
    public static void main(String[] args) {

        demoTryCatchFinally();
        demoMultiCatch();     
        demoTryWithResources();

    }


    static int divide(int a, int b){
        return a/b;
    }

    static void demoTryCatchFinally(){
        System.out.println("-- 2  try/ catch / finally --");
        try{
            int result = divide(10,0);
            System.out.println("Result: " + result);

        }
        catch (ArithmeticException e){
            System.out.println("Cannot divide " + e.getMessage());
        }
        finally {
            System.out.println("Finally block executed");
        }
    }
    static void demoMultiCatch(){
        System.out.println("-- 3  multi catch --");
        String[] inputs = { null, "4.4f", "123"};
        for (String input: inputs){
            try{
                int value = Integer.parseInt(input.trim());
            System.out.println("Parsed: " + value);
            }
            catch (NullPointerException | NumberFormatException e){
                System.out.println("Bad input(" + e.getClass().getSimpleName()+ ")");
            }
        }
        System.out.println("");
    }

        static void demoTryWithResources() {
        System.out.println("--- 4. try-with-resources ---");

        // Success case: create a temp file, then read it with auto-close
        try {
            Path tmp = Files.createTempFile("demo", ".txt");
            Files.writeString(tmp, "Hello from a file!");

            try (BufferedReader reader = new BufferedReader(new FileReader(tmp.toFile()))) {
                System.out.println("Read: " + reader.readLine());
            } // reader is closed automatically here

            Files.deleteIfExists(tmp);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        // Failure case: file doesn't exist
        try (BufferedReader reader = new BufferedReader(new FileReader("does_not_exist.txt"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        System.out.println();
    }

}
