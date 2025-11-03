import java.util.Scanner;

public class case3 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("Enter a number (if there more than one number,sparate them with a sepace): ");

        String line =input.nextLine();
        String [] parts = line.split (" ");
        int [] numbers = new int [parts.length];
            for (int i = 0;i <parts.length; i ++) {
                numbers [i] = Integer.parseInt(parts[i]);
            }
            int max=numbers [0];
            int min = numbers [0];
            int sum = 0;

            for (int n: numbers) {
                if (n>max) max =n;
                if (n>min) min =n;
                sum+=n;
            }
            double avg = (double) sum /
            numbers.length;

            System.out.println("the largest number: " + max);
            System.out.println("the lowes number: " + min);
            System.out.println("sum total: " + sum);

            System.out.println("Average: " + avg);

            System.out.println();

            input.close();
    }
}
