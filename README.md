
# GPA Calculator

A simple command-line GPA calculator in Java that weights each course by its credit hours.

## What it does
You type in each course's name, credit hours, and letter grade, and the program calculates your credit-weighted GPA on a 4.0 scale. A 4-credit class counts more than a 1-credit class, just like on a real transcript. It also checks your input, so an invalid grade or a non-numeric credit value asks you again instead of crashing.

## Screenshot
![screenshot](screenshot.png)

## How to run it
1. Install the Java Development Kit (JDK), version 11 or newer. You can check if you already have it by typing `javac -version` in a terminal.
2. Download this repository (green **Code** button, then **Download ZIP**) and unzip it, or clone it with `git clone`.
3. Open a terminal in the project folder.
4. Compile the program:
   ```
   javac GPACalculator.java
   ```
5. Run it:
   ```
   java GPACalculator
   ```
6. When it asks, type each course's name, credit hours, and letter grade (like `A`, `B+`, or `C-`), pressing Enter after each. Type `done` as the course name when you're finished, and it will print your GPA.

The grade scale (A = 4.0, A- = 3.7, B+ = 3.3, and so on) is in the `GRADE_POINTS` table at the top of `GPACalculator.java`. Change those numbers if your school uses a different scale.

## What I'd add next
- Support for pass/fail courses, which count for credit but not toward GPA.
- Saving courses to a file so you don't have to retype them each semester.
