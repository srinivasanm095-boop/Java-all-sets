SETB - Java Programs

Files:
Q1.java - Simple interest and total repayment
Q2.java - Character type identification
Q3.java - Product of digits
Q4.java - Fibonacci series up to N terms
Q5.java - Count positive, negative and zero array elements
Q6.java - ATM PIN verification (predefined PIN: 1234, maximum 3 attempts)
Q7.java - Find the missing number without sorting or searching

How to compile and run (Windows Command Prompt / VS Code terminal):
1. Open this folder in VS Code or Command Prompt.
2. Compile one question, for example:
   javac Q1.java
3. Run it:
   java Q1

Repeat with Q2, Q3, etc. Each program is independent.

Q7 input format:
First enter the array size (the array has N-1 elements), then enter its elements.
Example:
5
1 2 4 5 6
Output:
Missing Number: 3

Q7 uses the sum formula N*(N+1)/2. Since the array has N-1 elements,
N is array length + 1. This handles a missing first or last number too.
