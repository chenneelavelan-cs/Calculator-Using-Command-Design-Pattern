package CalculatorUsingCommandDP;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Calculator calculator = new Calculator(10);
        
        // while true log this is its current value.. what operation you want to do, add/multiply/undo/exit
        // take input from user accordingly perform operation
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nCurrent Value: " + calculator.getValue());
            System.out.println("Select an operation:");
            System.out.println("1. Add");
            System.out.println("2. Multiply");
            System.out.println("3. Subtract");
            System.out.println("4. Divide");
            System.out.println("5. Undo Last Operation");
            System.out.println("6. Redo Last Operation");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            // use line for safety
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Enter value to add: ");
                    int addValue = Integer.parseInt(scanner.nextLine());
                    Operation addOperation = new AddOperation(addValue);
                    calculator.executeOperation(addOperation);
                    break;
                case "2":
                    System.out.print("Enter value to multiply: ");
                    int multiplyValue = Integer.parseInt(scanner.nextLine());
                    Operation multiplyOperation = new MultiplyOperation(multiplyValue);
                    calculator.executeOperation(multiplyOperation);
                    break;
                case "3":
                    System.out.print("Enter value to subtract: ");
                    int subtractValue = Integer.parseInt(scanner.nextLine());
                    Operation subtractOperation = new SubtractOperation(subtractValue);
                    calculator.executeOperation(subtractOperation);
                    break;
                case "4":
                    System.out.print("Enter value to divide: ");
                    int divideValue = Integer.parseInt(scanner.nextLine());
                    Operation divideOperation = new DivideOperation(divideValue);
                    calculator.executeOperation(divideOperation);
                    break;
                case "5":
                    calculator.undoLastOperation();
                    break;
                case "6":
                    calculator.redoLastOperation();
                    break;
                case "7":
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
    }
}
