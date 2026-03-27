public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Java working in VS Code");
        System.out.println("Sum: " + add(5, 10));
        System.out.println("Subtraction: " + subtract(10, 5));
    }
    
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }
}