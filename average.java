import java.util.Scanner;
public class average {
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		double[] exam = new double[3];
		System.out.println("Enter the exams scores (0-100):");
		
		for(int i = 0 ; i < 3; i++){
			System.out.print("enter score " + (i + 1) + ": ");
			while(true){
				if(input.hasNextDouble()){
					double score = input.nextDouble();
					if(score <= 100 && score >= 0){
						exam[i] = score;
						break;
					}
					else{
					    System.out.println("you should enter a number 0-100");
					    System.out.print("enter score " + (i + 1) + ": ");
					}
				}
				else{
					System.out.println("you should enter a number 0-100");
					System.out.print("enter score " + (i + 1) + ": ");
					input.next();
				}
			}
		}
		double average = (exam[0] * 0.25) + (exam[1] * 0.35) + (exam[2] * 0.40);
		
		System.out.println("Weighted Average = " + average);
		System.out.println("Total Points = " + ((int)average));
	}
}
