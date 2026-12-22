public class FoundationExamples {

    public static int sumArray(int[] numbers) {
        int total = 0;

        for (int index = 0; index < numbers.length; index++) {
            total += numbers[index];
        }

        return total;
    }

    public static int countEvenNumbers(int[] numbers) {
        int count = 0;

        for (int value : numbers) {
            if (value % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static int[] reversedCopy(int[] numbers) {
        int[] reversed = new int[numbers.length];

        for (int index = 0; index < numbers.length; index++) {
            reversed[index] = numbers[numbers.length - 1 - index];
        }

        return reversed;
    }

    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            char leftCharacter = Character.toLowerCase(text.charAt(left));
            char rightCharacter = Character.toLowerCase(text.charAt(right));

            if (leftCharacter != rightCharacter) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static long factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers.");
        }

        if (number <= 1) {
            return 1;
        }

        return number * factorial(number - 1);
    }

    public static void main(String[] args) {
        int[] values = {4, 7, 2, 9};

        System.out.println("Sum: " + sumArray(values));
        System.out.println("Even count: " + countEvenNumbers(values));
        System.out.println("Palindrome: " + isPalindrome("Level"));
        System.out.println("Factorial 5: " + factorial(5));
    }
}
