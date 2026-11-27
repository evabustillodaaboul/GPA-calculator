Tools I used

I used Claude (Sonnet 5.5) to build GPACalculator.java. Claude wrote essentially all of the code in the file. I pulled the code from GitHub in Windows PowerShell 5.1, compiled it with javac, ran it with java, and tested it with sample courses. I also used Gemini AI to enhance my writing and communicate my reports.

What it got right

In my test run, the GPA math worked out. For Calculus (4.0 credits, A), Programming (3.0 credits, B+), Macro (3.0 credits, C-), Jour (3.0 credits, A), and CS (1.0 credit, A), the total was 47.0 grade points across 14.0 credits, giving 3.36. When I typed A for Jour credit hours, the program caught it and asked for a number like 3 or 4. Typing done also ended the loop and printed the summary.

What it got wrong

Failure 1: Lowercase letter grades treated as invalid
What I asked for: I asked for a GPA calculator that accepts normal letter grades like A, B+, and C-.

What it gave me: The code only matched uppercase letters, so entering b+ or a got rejected as an invalid grade.

Why it was wrong: Students type lowercase grades all the time, and rejecting valid letters just because of casing is bad input handling.

How I figured out it was wrong: I tested b+ during a run and saw the program reject a real grade.

How I fixed it: I converted the grade input with .toUpperCase() and .trim() before checking the grade table, then re-tested lowercase grades.

Failure 2: Zero credits allowed without a guard
What I asked for: I asked for credit-weighted GPA calculation that handles course inputs cleanly.

What it gave me: The program let me enter 0 credit hours for a test course and still tried to divide total grade points by total credits.

Why it was wrong: A 0-credit course should not be added as a normal weighted credit entry, and 0 total credits breaks division.

How I figured out it was wrong: I entered 0 credits in a test run and checked what the summary and GPA calculation did.

How I fixed it: I added a check requiring credit hours to be greater than 0 and guarded against zero total credits before dividing.

What I had to understand myself

At first I ran javac and java in C:\Users\Eva where GPACalculator.java was not there yet, and I pasted a prompt line into PowerShell and hit errors like ClassNotFoundException and Credit : The term 'Credit' is not recognized. I had to understand that I needed to cd $HOME\GPA-calculator, run git pull to get the file, and run javac and java inside that folder. I also had to check the math and edge cases myself instead of assuming the program was right just because it ran.

What I'd do differently
Next time, I would tell Claude the exact grading scale, casing rules, and credit limits up front before generating the code. I would also test edge cases like lowercase grades, 0 credits, and bad inputs right away instead of stopping after one clean run.
