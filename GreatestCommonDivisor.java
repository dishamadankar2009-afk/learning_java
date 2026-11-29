import java.util.Scanner;

public class function {
	
	public static int greatestCommonDivisor(int a, int b){
	    int gcd = 1;
	    
	    for(int i=1; i<=a && i<=b; i++){
	        if(a%i ==0 && b%i == 0){
	            gcd = i;
	        }
	    }
	    return gcd;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a= sc.nextInt();
		int b = sc.nextInt();
		
		System.out.print(greatestCommonDivisor(a, b));
	}
}
