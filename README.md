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
- The new prompt asked for "a Java method that returns the largest integer in an array." The AI's method begins with max set to the first element. It then loops through the rest of the array and replaces max whenever it finds a bigger number. If the array is null or empty, it throws an IllegalArgumentException. The AI named the method findMax, but main and the tests call findResult, so I renamed it to findResult to match.

What improved:
- Iteration 1 had 0 tests passing. Now 3 of 4 pass: testBasicArray, testSingleValue, and testNegativeNumbers. The method finds the largest value correctly, and that includes arrays where every number is negative, because it starts from the first element and not from 0.

What still failed and why:
- testEmptyArray still fails, which is what I predicted. The test expected the method to return Integer.MIN_VALUE (-2147483648) for an empty array. Instead, line 5 throws an IllegalArgumentException with the message "Array must not be null or empty." throw stops the method before it ever reaches return, so the test got a crash and not a number. My prompt never said what to do with an empty array, so the AI picked its own behavior, and it didn't match what the test wanted.

Commit message:
- Iteration 2: largest value implementation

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