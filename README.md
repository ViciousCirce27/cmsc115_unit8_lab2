# Reflection – AI Number Program Lab

##  Student Name:
Julia Nelson

##  GitHub Repository Link:
https://github.com/ViciousCirce27/cmsc115_unit8_lab2

## Iteration 1

What the AI code does:
-  It always returns 0, whatever array you pass in. The method sets int result = 0;, has only a comment where the logic should be, and then returns result without changing it. So {3, 7, 2, 9, 4}, an empty array and an array of negative numbers all return 0. I was surprised that the vague prompt gave a vague answer. I expected the AI to fill in the blanks more

Tests passed/failed:
- 0 passed and 4 failed:

- testBasicArray: expected 9, got 0
- testEmptyArray: expected -2147483648 (Integer.MIN_VALUE), got 0
- testSingleValue: got 0 (expected value 42)
- testNegativeNumbers: expected -1, got 0

What surprised you:
- The AI didn't guess what findResult should do. It saw that the prompt never said what "result" meant, so it wrote a placeholder, said the logic was missing, and asked me to clarify. It listed possible meanings like sum, max, min and count. It also added a main method with a sample array so I could test it. That made the failing tests useful, because they showed what the prompt left out: the method should return the largest value, and Integer.MIN_VALUE for an empty array.

Commit message:
- Iteration 1: AI-generated implementation

---

## Iteration 2

What changed:
-

What improved:
-

What still failed and why:
-

Commit message:
-

---

## Iteration 3

Final behavior:
-

What was fixed:
-

What you learned:
-

Commit message:
-

---

## Final Reflection

- How did AI responses change across prompts?
- How did testing affect your changes?
- What did version control help you understand?