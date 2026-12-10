package coffee;

public class ExceptionDemo {
    public static void main(String[] args) {

        demoTryCatchFinally();
        demoMultiCatch();        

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
        String[] input = { null, "abc", "123"};
        for (String str: input){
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









}
