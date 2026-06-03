import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// Main application class for the advanced calculator
public class AdvancedCalculator {

    private ArrayList<String> history;
    private Scanner scanner;

    // Constructor initializes history storage and scanner
    public AdvancedCalculator() {
        history = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        AdvancedCalculator app = new AdvancedCalculator();
        app.start();
    }

    // Run the main menu loop until the user exits
    private void start() {
        while (true) {
            printMainMenu();
            int choice = getIntInput("Select an option:");
            switch (choice) {
                case 1:
                    arithmeticCalculatorMenu();
                    break;
                case 2:
                    scientificCalculatorMenu();
                    break;
                case 3:
                    showHistory();
                    break;
                case 4:
                    clearHistory();
                    break;
                case 5:
                    printExitMessage();
                    return;
                default:
                    System.out.println("Invalid option. Please choose a number between 1 and 5.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("========================================");
        System.out.println("         ADVANCED CALCULATOR");
        System.out.println("========================================");
        System.out.println("1. Arithmetic Calculator");
        System.out.println("2. Scientific Calculator");
        System.out.println("3. View History");
        System.out.println("4. Clear History");
        System.out.println("5. Exit");
        System.out.println("========================================");
    }

    private void arithmeticCalculatorMenu() {
        ArithmeticCalculator calculator = new ArithmeticCalculator();

        while (true) {
            System.out.println("\nArithmetic Calculator Features:\n");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Modulus");
            System.out.println("6. Power");
            System.out.println("7. Square Root");
            System.out.println("8. Percentage");
            System.out.println("9. Back to Main Menu\n");

            int choice = getIntInput("Choose arithmetic operation:");
            try {
                switch (choice) {
                    case 1:
                        performArithmetic(calculator, "Addition", "+");
                        break;
                    case 2:
                        performArithmetic(calculator, "Subtraction", "-");
                        break;
                    case 3:
                        performArithmetic(calculator, "Multiplication", "*");
                        break;
                    case 4:
                        performArithmetic(calculator, "Division", "/");
                        break;
                    case 5:
                        performArithmetic(calculator, "Modulus", "%");
                        break;
                    case 6:
                        performPower(calculator);
                        break;
                    case 7:
                        performSquareRoot(calculator);
                        break;
                    case 8:
                        performPercentage(calculator);
                        break;
                    case 9:
                        return;
                    default:
                        System.out.println("Please select a valid arithmetic option.");
                }
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void scientificCalculatorMenu() {
        ScientificCalculator calculator = new ScientificCalculator();

        while (true) {
            System.out.println("\nScientific Calculator Features:\n");
            System.out.println("1. Sin");
            System.out.println("2. Cos");
            System.out.println("3. Tan");
            System.out.println("4. Cot");
            System.out.println("5. Sec");
            System.out.println("6. Cosec");
            System.out.println("7. Log");
            System.out.println("8. Natural Log");
            System.out.println("9. Factorial");
            System.out.println("10. Square");
            System.out.println("11. Cube");
            System.out.println("12. Cube Root");
            System.out.println("13. Absolute Value");
            System.out.println("14. Exponential");
            System.out.println("15. Ceiling");
            System.out.println("16. Floor");
            System.out.println("17. Back to Main Menu\n");

            int choice = getIntInput("Choose scientific operation:");
            try {
                switch (choice) {
                    case 1:
                        performScientific(calculator, "Sin", "sin", "degree");
                        break;
                    case 2:
                        performScientific(calculator, "Cos", "cos", "degree");
                        break;
                    case 3:
                        performScientific(calculator, "Tan", "tan", "degree");
                        break;
                    case 4:
                        performScientific(calculator, "Cot", "cot", "degree");
                        break;
                    case 5:
                        performScientific(calculator, "Sec", "sec", "degree");
                        break;
                    case 6:
                        performScientific(calculator, "Cosec", "cosec", "degree");
                        break;
                    case 7:
                        performScientific(calculator, "Log", "log", "value");
                        break;
                    case 8:
                        performScientific(calculator, "Natural Log", "ln", "value");
                        break;
                    case 9:
                        performFactorial(calculator);
                        break;
                    case 10:
                        performScientific(calculator, "Square", "square", "value");
                        break;
                    case 11:
                        performScientific(calculator, "Cube", "cube", "value");
                        break;
                    case 12:
                        performScientific(calculator, "Cube Root", "cuberoot", "value");
                        break;
                    case 13:
                        performScientific(calculator, "Absolute Value", "abs", "value");
                        break;
                    case 14:
                        performScientific(calculator, "Exponential", "exp", "value");
                        break;
                    case 15:
                        performScientific(calculator, "Ceiling", "ceil", "value");
                        break;
                    case 16:
                        performScientific(calculator, "Floor", "floor", "value");
                        break;
                    case 17:
                        return;
                    default:
                        System.out.println("Please select a valid scientific option.");
                }
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void performArithmetic(ArithmeticCalculator calculator, String operation, String symbol) {
        double first = getDoubleInput("\nEnter first number:");
        double second = getDoubleInput("Enter second number:");
        calculator.setOperands(first, second);
        double result = calculator.compute(operation);
        String expression = String.format("%s %s %s", formatNumber(first), symbol, formatNumber(second));
        String answer = formatNumber(result);
        addHistory(String.format("%s = %s", expression, answer));
        displayResult(operation, expression, answer);
    }

    private void performPower(ArithmeticCalculator calculator) {
        double base = getDoubleInput("\nEnter base:");
        double exponent = getDoubleInput("Enter exponent:");
        calculator.setOperands(base, exponent);
        double result = calculator.power(base, exponent);
        String expression = String.format("%s ^ %s", formatNumber(base), formatNumber(exponent));
        String answer = formatNumber(result);
        addHistory(String.format("%s = %s", expression, answer));
        displayResult("Power", expression, answer);
    }

    private void performSquareRoot(ArithmeticCalculator calculator) {
        double value = getDoubleInput("\nEnter number for square root:");
        double result = calculator.squareRoot(value);
        String expression = String.format("√%s", formatNumber(value));
        String answer = formatNumber(result);
        addHistory(String.format("%s = %s", expression, answer));
        displayResult("Square Root", expression, answer);
    }

    private void performPercentage(ArithmeticCalculator calculator) {
        double value = getDoubleInput("\nEnter value:");
        double percent = getDoubleInput("\nEnter percentage:");
        double result = calculator.percentage(value, percent);
        String expression = String.format("%s%% of %s", formatNumber(percent), formatNumber(value));
        String answer = formatNumber(result);
        addHistory(String.format("%s = %s", expression, answer));
        displayResult("Percentage", expression, answer);
    }

    private void performScientific(ScientificCalculator calculator, String operation, String symbol, String inputType) {
        double value = getDoubleInput("\nEnter value:");
        double result;

        switch (symbol) {
            case "sin":
                result = calculator.sin(value);
                break;
            case "cos":
                result = calculator.cos(value);
                break;
            case "tan":
                result = calculator.tan(value);
                break;
            case "cot":
                result = calculator.cot(value);
                break;
            case "sec":
                result = calculator.sec(value);
                break;
            case "cosec":
                result = calculator.cosec(value);
                break;
            case "log":
                result = calculator.log(value);
                break;
            case "ln":
                result = calculator.ln(value);
                break;
            case "square":
                result = calculator.square(value);
                break;
            case "cube":
                result = calculator.cube(value);
                break;
            case "cuberoot":
                result = calculator.cubeRoot(value);
                break;
            case "abs":
                result = calculator.absolute(value);
                break;
            case "exp":
                result = calculator.exponential(value);
                break;
            case "ceil":
                result = calculator.ceiling(value);
                break;
            case "floor":
                result = calculator.floor(value);
                break;
            default:
                throw new IllegalArgumentException("Unsupported scientific operation.");
        }

        String expression;
        if (symbol.equals("square")) {
            expression = String.format("%s ^ 2", formatNumber(value));
        } else if (symbol.equals("cube")) {
            expression = String.format("%s ^ 3", formatNumber(value));
        } else if (symbol.equals("cuberoot")) {
            expression = String.format("∛%s", formatNumber(value));
        } else if (symbol.equals("abs")) {
            expression = String.format("abs(%s)", formatNumber(value));
        } else if (symbol.equals("exp")) {
            expression = String.format("e^(%s)", formatNumber(value));
        } else if (symbol.equals("ceil") || symbol.equals("floor")) {
            expression = String.format("%s(%s)", symbol, formatNumber(value));
        } else {
            expression = String.format("%s(%s)", symbol, formatNumber(value));
        }

        String answer = formatNumber(result);
        addHistory(String.format("%s = %s", expression, answer));
        displayResult(operation, expression, answer);
    }

    private void performFactorial(ScientificCalculator calculator) {
        int value = getIntInput("\nEnter a non-negative integer for factorial:");
        if (value < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        double result = calculator.factorial(value);
        String expression = String.format("%d!", value);
        String answer = formatNumber(result);
        addHistory(String.format("%s = %s", expression, answer));
        displayResult("Factorial", expression, answer);
    }

    private int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                try {
                    double parsed = Double.parseDouble(input);
                    if (parsed == Math.rint(parsed)) {
                        return (int) parsed;
                    }
                } catch (NumberFormatException ignored) {
                    // fall through to invalid message
                }
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt + " ");
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
            }
        }
    }

    private void displayResult(String operation, String expression, String answer) {
        System.out.println("\n====================================================");
        System.out.println("                 RESULT");
        System.out.println("====================================================");
        System.out.printf("Operation : %s\n", operation);
        System.out.printf("Expression: %s\n", expression);
        System.out.printf("Answer    : %s\n", answer);
        System.out.println("====================================================\n");
    }

    private String formatNumber(double value) {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }

    private void showHistory() {
        System.out.println("\n====================================================");
        System.out.println("                    HISTORY");
        System.out.println("====================================================");
        if (history.isEmpty()) {
            System.out.println("No history records found.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.printf("%d. %s\n", i + 1, history.get(i));
            }
        }
        System.out.println("====================================================\n");
    }

    private void clearHistory() {
        history.clear();
        System.out.println("History has been cleared.\n");
    }

    private void addHistory(String record) {
        history.add(record);
    }

    private void printExitMessage() {
        System.out.println("Thank you for using Advanced Calculator. Goodbye!");
    }
}

// Abstract base class for calculator behavior
abstract class Calculator {
    protected String operationName;

    public Calculator(String operationName) {
        this.operationName = operationName;
    }

    public String getOperationName() {
        return operationName;
    }

    public abstract double compute(String operation);
}

// Arithmetic calculator implements basic math operations
class ArithmeticCalculator extends Calculator {

    private double firstValue;
    private double secondValue;

    public ArithmeticCalculator() {
        super("Arithmetic");
    }

    public void setOperands(double firstValue, double secondValue) {
        this.firstValue = firstValue;
        this.secondValue = secondValue;
    }

    @Override
    public double compute(String operation) {
        switch (operation) {
            case "Addition":
                return add(firstValue, secondValue);
            case "Subtraction":
                return subtract(firstValue, secondValue);
            case "Multiplication":
                return multiply(firstValue, secondValue);
            case "Division":
                return divide(firstValue, secondValue);
            case "Modulus":
                return modulus(firstValue, secondValue);
            default:
                throw new IllegalArgumentException("Unsupported arithmetic operation.");
        }
    }

    public double add(double value1, double value2) {
        return value1 + value2;
    }

    public double subtract(double value1, double value2) {
        return value1 - value2;
    }

    public double multiply(double value1, double value2) {
        return value1 * value2;
    }

    public double divide(double value1, double value2) {
        if (value2 == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return value1 / value2;
    }

    public double modulus(double value1, double value2) {
        if (value2 == 0) {
            throw new ArithmeticException("Cannot calculate modulus with zero.");
        }
        return value1 % value2;
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double power(double base) {
        return Math.pow(base, 2);
    }

    public double squareRoot(double value) {
        if (value < 0) {
            throw new ArithmeticException("Square root of a negative number is not allowed.");
        }
        return Math.sqrt(value);
    }

    public double percentage(double value, double percent) {
        return (value * percent) / 100.0;
    }
}

// Scientific calculator implements advanced math operations
class ScientificCalculator extends Calculator {

    public ScientificCalculator() {
        super("Scientific");
    }

    @Override
    public double compute(String operation) {
        throw new UnsupportedOperationException("Use dedicated methods for scientific operations.");
    }

    public double sin(double degrees) {
        return Math.sin(Math.toRadians(degrees));
    }

    public double cos(double degrees) {
        return Math.cos(Math.toRadians(degrees));
    }

    public double tan(double degrees) {
        return Math.tan(Math.toRadians(degrees));
    }

    public double cot(double degrees) {
        double tanValue = tan(degrees);
        if (tanValue == 0) {
            throw new ArithmeticException("Cotangent is undefined for this angle.");
        }
        return 1.0 / tanValue;
    }

    public double sec(double degrees) {
        double cosValue = cos(degrees);
        if (cosValue == 0) {
            throw new ArithmeticException("Secant is undefined for this angle.");
        }
        return 1.0 / cosValue;
    }

    public double cosec(double degrees) {
        double sinValue = sin(degrees);
        if (sinValue == 0) {
            throw new ArithmeticException("Cosecant is undefined for this angle.");
        }
        return 1.0 / sinValue;
    }

    public double log(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Logarithm value must be greater than zero.");
        }
        return Math.log10(value);
    }

    public double ln(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Natural log value must be greater than zero.");
        }
        return Math.log(value);
    }

    public double factorial(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        double result = 1;
        for (int i = 1; i <= value; i++) {
            result *= i;
        }
        return result;
    }

    public double square(double value) {
        return value * value;
    }

    public double cube(double value) {
        return value * value * value;
    }

    public double cubeRoot(double value) {
        return Math.cbrt(value);
    }

    public double absolute(double value) {
        return Math.abs(value);
    }

    public double exponential(double value) {
        return Math.exp(value);
    }

    public double ceiling(double value) {
        return Math.ceil(value);
    }

    public double floor(double value) {
        return Math.floor(value);
    }
}
