public class NumberProgram {

    public static int findResult(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (numbers.length == 0) {
            return Integer.MIN_VALUE;      // empty array: no largest value
        }

        int max = numbers[0];              // start with the first element
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];          // found a bigger one, so remember it
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] test = {4, 7, 2, 9, 5};
        System.out.println("Result: " + findResult(test));
    }
}