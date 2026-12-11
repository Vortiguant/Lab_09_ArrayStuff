import java.util.Random;
import java.util.Scanner;

public class ArrayStuff {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        int[] dataPoints = new int[100];
        for (int index = 0; index < dataPoints.length; index++) {
            dataPoints[index] = random.nextInt(100) + 1;
        }

        for (int index = 0; index < dataPoints.length; index++) {
            if (index > 0) {
                System.out.print(" | ");
            }
            System.out.print(dataPoints[index]);
        }
        System.out.println();

        int sum = 0;
        for (int value : dataPoints) {
            sum += value;
        }
        System.out.println("The sum of dataPoints is " + sum + ".");
        System.out.println("The average of dataPoints is " + (double) sum / dataPoints.length + ".");

        int countValue = SafeInput.getRangedInt(input, "Value to count", 1, 100);
        int count = 0;
        for (int value : dataPoints) {
            if (value == countValue) {
                count++;
            }
        }
        System.out.println("The value " + countValue + " occurs " + count + " time(s).");

        int findValue = SafeInput.getRangedInt(input, "Value to find", 1, 100);
        int firstIndex = -1;
        for (int index = 0; index < dataPoints.length; index++) {
            if (dataPoints[index] == findValue) {
                firstIndex = index;
                break;
            }
        }
        if (firstIndex == -1) {
            System.out.println("The value " + findValue + " was not found.");
        } else {
            System.out.println("The value " + findValue + " was first found at array index " + firstIndex + ".");
        }

        int minimum = dataPoints[0];
        int maximum = dataPoints[0];
        for (int index = 1; index < dataPoints.length; index++) {
            int value = dataPoints[index];
            if (value < minimum) {
                minimum = value;
            }
            if (value > maximum) {
                maximum = value;
            }
        }
        System.out.println("The minimum is " + minimum + " and the maximum is " + maximum + ".");
        System.out.println("Average of dataPoints is: " + getAverage(dataPoints));
    }

    public static double getAverage(int[] values) {
        int sum = 0;
        for (int value : values) {
            sum += value;
        }
        return (double) sum / values.length;
    }
}
