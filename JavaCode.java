import java.util.Scanner;
public class JavaCode {
	public static final int SIZE = 11;
	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		System.out.println("Enter the temperature for 10 different days, and the average will be calculated.");
		double[] temperatures = new double[SIZE];
		for(int i = 1;i < temperatures.length;i++)
		{
			System.out.println("What was the temperature on day "+i+"?");
			double NewTemperature = keyboard.nextDouble();
			temperatures[i] = NewTemperature;
		}
		double Average = 0.0;
		for(int i = 0; i < temperatures.length;i++)
		{
			Average += temperatures[i];
		}
		Average /= 10.0;
		System.out.println("The average of all the days' temperatures was "+Average);
		System.out.print("The days that were under the average were:\n");
		for(int i = 1;i < temperatures.length;i++)
		{
			if(temperatures[i] < Average)
			{
				System.out.print("\nDay "+i+" with a temperature of "+temperatures[i]);
			}
		}	
	}
}
