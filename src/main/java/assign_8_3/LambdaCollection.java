package assign_8_3;

import java.util.ArrayList;

public class LambdaCollection {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(5);
        numbers.add(8);
        numbers.add(20);
        numbers.add(15);
        numbers.add(3);
        numbers.add(12);

        // Remove even numbers
        numbers.removeIf(n -> n % 2 == 0);

        // Double odd numbers
        numbers.replaceAll(n -> n * 2);

        // Calculate sum using lambda
        int[] sum = {0};

        numbers.forEach(n -> sum[0] = sum[0] + n);

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum: " + sum[0]);
    }
}
