# ☕ Advanced Calculator - Core Java Console App

## 🚀 Overview
`AdvancedCalculator.java` is a single-file Core Java console application with a polished menu interface. It supports both arithmetic and scientific calculations, stores history in an `ArrayList`, and uses object-oriented programming principles like classes, constructors, inheritance, abstraction, method overloading, and polymorphism.

## 🧠 Features
- **Arithmetic Calculator**
  - Addition
  - Subtraction
  - Multiplication
  - Division
  - Modulus
  - Power
  - Square Root
  - Percentage
- **Scientific Calculator**
  - Sin, Cos, Tan
  - Cot, Sec, Cosec
  - Log (base 10) and Natural Log
  - Factorial
  - Square, Cube, Cube Root
  - Absolute Value
  - Exponential
  - Ceiling and Floor
- **History Tracking**
  - Records every calculation automatically
  - View history in numbered format
  - Clear history option available
- **Input Validation**
  - Handles invalid menu input
  - Handles invalid numeric input
  - Handles divide-by-zero and invalid math conditions
- **Console UI**
  - Result displayed in a neat box structure
  - Uses `System.out.printf()` for aligned formatting
  - Clean and beginner-friendly text interface

## 🧾 Input / Output Example
### Example console session
```text
========================================
         ADVANCED CALCULATOR
========================================
1. Arithmetic Calculator
2. Scientific Calculator
3. View History
4. Clear History
5. Exit
========================================
Select an option: 1

Arithmetic Calculator Features:
1. Addition
2. Subtraction
3. Multiplication
4. Division
5. Modulus
6. Power
7. Square Root
8. Percentage
9. Back to Main Menu
Choose arithmetic operation: 1

Enter first number: 10.5
Enter second number: 20

====================================================
                 RESULT
====================================================
Operation : Addition
Expression: 10.5 + 20
Answer    : 30.5
====================================================

Arithmetic Calculator Features:
1. Addition
2. Subtraction
3. Multiplication
4. Division
5. Modulus
6. Power
7. Square Root
8. Percentage
9. Back to Main Menu
Choose arithmetic operation: 9

========================================
         ADVANCED CALCULATOR
========================================
1. Arithmetic Calculator
2. Scientific Calculator
3. View History
4. Clear History
5. Exit
========================================
Select an option: 3

====================================================
                    HISTORY
====================================================
1. 10.5 + 20 = 30.5
====================================================
```

## 💻 Technologies Used
- `Java SE` (Core Java)
- `ArrayList` for history storage
- `Scanner` for user input
- `BigDecimal` for clean number formatting
- `Exception Handling` for invalid input and math errors
- `Object-Oriented Programming` concepts

## ▶️ Run the App
1. Compile:
   ```bash
   javac AdvancedCalculator.java
   ```
2. Run:
   ```bash
   java AdvancedCalculator
   ```

