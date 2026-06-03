# ☕ Advanced Calculator

## ✨ Professional Java Console Calculator
A polished Core Java console application that delivers both arithmetic and scientific calculations with a clean menu interface, history tracking, and reliable input validation.

---

## 📌 Highlights
- **All-in-one calculator**: arithmetic + scientific operations
- **History management**: view and clear previous calculations
- **Robust input validation**: avoids invalid entries and math errors
- **Console-friendly UI**: formatted output with clear structure
- **Single-file Java project**: easy to compile and run

---

## 🚀 Features
### Arithmetic Operations
- Addition
- Subtraction
- Multiplication
- Division
- Modulus
- Power
- Square root
- Percentage

### Scientific Operations
- Sine, Cosine, Tangent
- Cotangent, Secant, Cosecant
- Logarithm (base 10)
- Natural logarithm
- Factorial
- Square, Cube
- Cube root
- Absolute value
- Exponential
- Ceiling and Floor

### User Experience
- Automatically records every calculation
- Displays history in numbered order
- Clears history on demand
- Uses `System.out.printf()` for aligned output
- Structured result boxes for readability

---

## 🧾 Demo Console Flow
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

---

## 🛠️ Build & Run
1. Compile the application:
   ```bash
   javac AdvancedCalculator.java
   ```
2. Run the application:
   ```bash
   java AdvancedCalculator
   ```

---

## 📚 Technical Details
- Written in **Core Java (Java SE)**
- Uses **`ArrayList`** for storing calculation history
- Uses **`Scanner`** for command-line input
- Uses **`BigDecimal`** for accurate number formatting
- Includes **exception handling** for invalid inputs and math edge cases
- Demonstrates **OOP principles** such as constructors, abstraction, inheritance, method overloading, and polymorphism

---

## ✅ Notes
- Best suited for learning Java console applications
- Easy to extend with new operations or persistence support
- Designed with a student-friendly interface and clean output formatting

