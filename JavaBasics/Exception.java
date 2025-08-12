package JavaBasics;

public class Exception {
    public static void main(String[] args)
{
    try {
    int result = 10;
    int sum = result/0;
    System.out.println(sum);
} catch (ArithmeticException e) {
    System.out.println("Cannot divide by zero!");
} finally {
    System.out.println("Cleanup code runs here.");
}

}
}
