import java.util.Scanner;

public class obesityRate {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter your weight in kilograms: ");
		double weight = input.nextDouble();
		
		System.out.print("Enter your height in meter: ");
		double height = input.nextDouble();
		
		double bmi = weight / (height * height);
		
		System.out.println("Your BMI is " + bmi + " kg/m^2");
		
		if (bmi < 18.5) {
			System.out.println("You are underweight");
		} else if (bmi < 25) {
			System.out.println("You are within the normal weight range");
		} else if (bmi < 30) {
			System.out.println("You are overweight");
		} else if (bmi < 35) {
			System.out.println("You are in obesity class I");
		} else if (bmi < 40) {
			System.out.println("You are in obesity class II");
		} else {
			System.out.println("You are in obesity class III");
			input.close();
		}
	
	}

}