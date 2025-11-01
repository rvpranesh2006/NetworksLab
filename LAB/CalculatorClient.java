
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class CalculatorClient {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Registry registry = LocateRegistry.getRegistry("localhost");

            Calculator calculator = (Calculator) registry.lookup("CalculatorService");

            System.out.println("Remote Calculator Client");
            System.out.println("-------------------------");

            while (true) {
                System.out.print("Enter first number (or 'exit' to quit): ");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("exit")) break;

                double a;
                try {
                    a = Double.parseDouble(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number, try again.");
                    continue;
                }

                System.out.print("Enter second number: ");
                double b;
                try {
                    b = Double.parseDouble(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number, try again.");
                    continue;
                }

                System.out.print("Choose operation (+, -, *, /): ");
                String op = scanner.nextLine();

                try {
                    double result;
                    switch (op) {
                        case "+":
                            result = calculator.add(a, b);
                            break;
                        case "-":
                            result = calculator.subtract(a, b);
                            break;
                        case "*":
                            result = calculator.multiply(a, b);
                            break;
                        case "/":
                            result = calculator.divide(a, b);
                            break;
                        default:
                            System.out.println("Invalid operation.");
                            continue;
                    }
                    System.out.printf("Result: %.4f\n\n", result);
                } catch (ArithmeticException ae) {
                    System.out.println("Error: " + ae.getMessage());
                }
            }

            System.out.println("Client exiting...");
        } catch (Exception e) {
            System.err.println("Client exception: " + e);
            e.printStackTrace();
        }
    }
}

