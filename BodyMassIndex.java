import java.util.Scanner;

public class BodyMassIndex {
    public static void main(String[] args) {
        /*
         * BMI=weight/height
         * BMI<18.5pow 2 underweight
         * 18.5<=BMi<25 normal
         * 25<=BMI<30.0 overweight
         * 30.0<=BMI obese
         */

        Scanner scanner = new Scanner(System.in);
        double weight, height, bmi;
        System.out.print("your weight in kilogram: ");
        weight = scanner.nextDouble();
        System.out.print("your height in meter: ");
        height = scanner.nextDouble();

        bmi = weight / (height * height);
        System.out.printf("%-20s%s", "bmi", "interpretation\n");
        if (bmi < 18.5) {
            System.out.printf("%-20.2f%s", bmi, "Underweight");
        }
        if ((bmi >= 18.5) & (bmi < 25)) {
            System.out.printf("%-20.2f%s", bmi, "normal");
        }
        if ((bmi >= 25) & (bmi < 30)) {
            System.out.printf("%-20.2f%s", bmi, "overweight");
        }
        if ((bmi >= 30)) {
            System.out.printf("%-20.2f%s", bmi, "obese");
        }

    }// main
}// class