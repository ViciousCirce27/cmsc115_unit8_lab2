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
- findResult now covers three cases:

- Normal array: returns the largest value. For {4, 7, 2, 9, 5} it returns 9. This also works when every number is negative, because the method starts with the first element and not 0.
- Empty array: returns Integer.MIN_VALUE (-2147483648).
- null: throws an IllegalArgumentException with the message "Array must not be null."

What was fixed:
- testEmptyArray was the only test that failed in Iteration 2. The old code checked numbers == null || numbers.length == 0 in a single line and threw an exception for both, so the method crashed before it could return a value. This time the null check and the empty check are separate. An empty array now returns Integer.MIN_VALUE, which is what the test expected, and all 4 tests pass.

What you learned:
- The AI only does what the prompt asks. When it isn't told what to do in a case, it picks its own behavior, and that choice may not match what the tests expect. In Iteration 2 my prompt never said what should happen with an empty array, so the AI decided to throw an error. Once I added that one sentence to the prompt, the last test passed. I also learned that the tests work like a specification: they show what the code should do, including edge cases like empty arrays. Reading the failure message showed me the difference between a wrong answer and a crash, and that told me exactly what to fix.

Commit message:
- Iteration 3: final version passing all tests

---

## Final Reflection

- How did AI responses change across prompts?
- The AI's code improved each time my prompt got more specific. In Iteration 1 the code didn't do what the tests expected, and 0 tests passed. In Iteration 2 I asked for "a method that returns the largest integer in an array." The AI then wrote a correct largest-value method and 3 of 4 tests passed. It also chose on its own to throw an exception for an empty array, because my prompt never said what to do in that case. In Iteration 3 I told it to return Integer.MIN_VALUE for an empty array, and it changed only that part, keeping the rest of the method the same. The AI filled any gap in my prompt with a guess, and the guess wasn't always what I needed.
- How did testing affect your changes?
- The tests showed me exactly what to change next, so I didn't have to guess. After Iteration 2 the results pointed to testEmptyArray, and the error message showed that the method crashed with an IllegalArgumentException where the test expected a number. That told me the problem was how the code handled empty arrays, and the largest-value logic itself was fine. Before running each test, I predicted the result, which made me read the code carefully first. I also learned that the tests describe what the code is supposed to do, including edge cases I hadn't thought about when I wrote my first prompt.
- What did version control help you understand?
- Committing after each iteration gave me a record of how the code changed and why. Each commit message said what that version did, such as "largest value implementation" and then "final version passing all tests." Looking back at the commits lets me see which change fixed which problem. If a later change had broken something, I could have gone back to a version that worked. Version control turned the lab into a step-by-step history where I could compare each version and its test results with the next.Student Name:
(Enter your name here)

##  GitHub Repository Link:
(Insert your repository URL here)

## Iteration 1

What the AI code does:
-

Tests passed/failed:
-

What surprised you:
-

Commit message:
-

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