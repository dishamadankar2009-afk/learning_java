import java.util.Scanner;

public class function {
	
	public static void checkEligibility(int n){
	    if(n >= 18){
	        System.out.print("you are eligible for vote");
	    }else{
	        System.out.print("you are not eligible for vote");
	    }
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		checkEligibility(n);
	}
}
