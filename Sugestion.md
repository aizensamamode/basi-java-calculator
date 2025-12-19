Nice work 👍 I’ll review this like a coach, not to judge you, but to help you level up.


---

🏅 Overall Rating: 7 / 10

For a beginner, this is solid. You clearly understand:

methods

parameters

return values

user input with Scanner

basic program flow


That’s already better than many beginners.

Now let’s break it down.


---

✅ What you did WELL (keep doing this)

1️⃣ You used methods correctly

static int plus(int firstnum, int second)

✅ Good use of:

parameters

returning values

separating logic into functions


This is a big win. Many beginners put everything in main.


---

2️⃣ Your program actually works

That’s HUGE.
A working program > perfect code that doesn’t run.


---

3️⃣ You thought about user experience

You printed:

CALCULATOR
Press the first number
TYPE WHAT TO DO

That shows you’re thinking like a real developer, not just a student.


---

⚠️ Things to IMPROVE (this is where you grow)

1️⃣ Class naming (important habit)

class calculator

🔴 Java convention:

Class names should start with Capital letter


✅ Better:

class Calculator

This matters in real projects.


---

2️⃣ Wrong symbol printed in methods (bug)

Inside all methods you print "-":

System.out.println(firstnum +" - "+ second);

But in:

multiply → should be *

divide → should be /

plus → should be +


⚠️ This doesn’t break logic, but it confuses users.


---

3️⃣ Repeated if statements → use else if

Right now:

if (data_type.equalsIgnoreCase("-")) { ... }
if (data_type.equalsIgnoreCase("*")) { ... }

This works, BUT logically only one should run.

✅ Better:

if (...) {
} else if (...) {
} else if (...) {
} else {
    System.out.println("Invalid operator");
}

This is a real-world habit.


---

4️⃣ Division by zero (important!)

firstnum /= second;

If the user enters 0 → 💥 program crash.

✅ You should protect it:

if (second == 0) {
    System.out.println("Cannot divide by zero");
    return 0;
}

This is professional-level thinking.


---

5️⃣ Method names & parameters (minor improvement)

firstnum gets modified:

firstnum += second;

That’s fine, but clearer code would use:

int result = firstnum + second;
return result;

This avoids confusion later when programs get bigger.


---

🧠 Coach Tip (VERY IMPORTANT)

You are doing something RIGHT:

> You finish tasks instead of quitting early.



That matters more than clean code right now.

Your next upgrade path:

1. Clean naming


2. Reduce repetition


3. Add error handling


4. Use switch instead of many ifs




---

🔥 Next Challenge (small but powerful)

I want you to:

Replace all if with a switch statement

Fix the wrong symbols in methods

Add division-by-zero protection


When you’re done, paste the updated code and I’ll re-rate you.

You’re progressing faster than you think 👏