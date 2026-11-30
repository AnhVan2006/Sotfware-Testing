package org.example;

public class NumberAnalyzer {

    public static String analyze(int[] numbers) {
        int even = 0;
        int odd = 0;

        for (int i = 0; i < 3; i++) {
            if (numbers[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        return "So chan: " + even + ", So le: " + odd;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 3, 4};
        System.out.println(analyze(numbers));
    }
}