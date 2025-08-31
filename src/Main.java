import java.util.Scanner;

public class Main {
    public static <scanner> void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("введи число");
        float a = sc.nextFloat();
        System.out.println("Введи операцию (+, -, *, /)");
        char oper = sc.next().charAt(0);
        System.out.println("Введи число");
        float b = sc.nextFloat();

                if (oper == '+') {
                    float result = a + b;
                    System.out.println(a + " + " + b + " = " + result);
                } else if (oper == '-') {
                    float result = a - b;
                    System.out.println(a + " - " + b + " = " + result);
                } else if (oper == '*') {
                    float result = a * b;
                    System.out.println(a + " * " + b + " = " + result);
                } else if (oper == '/') {
                    float result = a / b;
                    System.out.println(a + " / " + b + " = " + result);
        }
    }
}
