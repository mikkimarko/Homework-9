//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {

        int[] inputArray1 = {1200, 800, 950, 1500, 700};
        double[] outputArray1 = new double[4];
        int sum = 0;
        int max = inputArray1[0];
        int min = inputArray1[0];
        for (int value : inputArray1) {
            sum += value;
            if (value > max) {
                max = value;
            }
            if (value < max) {
                min = value;
            }
        }
        double average = (double) sum / inputArray1.length;
        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = average;
        System.out.println("inputArray1: " + Arrays.toString(inputArray1));
        System.out.println("outputArray1: " + Arrays.toString(outputArray1));

        System.out.println();

        int[] inputArray2 = {630, 890, 2440, 1850, 1320};
        double[] outputArray2 = new double[5];
        for (int i = 0; i < inputArray2.length; i++)
            outputArray2[i] = inputArray2[i] * 0.13;
        System.out.println("inputArray2: " + Arrays.toString(inputArray2));
        System.out.println("outputArray2: " + Arrays.toString(outputArray2));

        System.out.println();

        int[] inputArrays3 = {4000, 5200, 8600, 3100, 2440};
        boolean[] outputArrays3 = new boolean[inputArrays3.length];
        for (int i = 0; i < inputArrays3.length; i++) {
            if (inputArrays3[i] > 5000) {
                outputArrays3[i] = true;
            } else {
                outputArrays3[i] = false;
            }
        }
        System.out.println("inputArray3: " + Arrays.toString(inputArrays3));
        System.out.println("outputArray3: " + Arrays.toString(outputArrays3));


        System.out.println();

        int[] inputArray4 = {5000, 237, -1985, 9000, 435};
        boolean outputArray4 = true;
        for (int balance : inputArray4) {
            if (balance < 0) {
                outputArray4 = false;
                break;
            }
        }
        System.out.println("inputArray4: " + Arrays.toString(inputArray4));
        System.out.print("outputArray4: " + outputArray4);


        System.out.println( );



        int[] inputArray5 = {347, 0, 8962, -198, 78541};
        int outputArray5 = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                outputArray5++;
            }
        }
        System.out.println("inputArray5: " + Arrays.toString(inputArray5));
        System.out.print("outputArray5: " + outputArray5);


    }

}