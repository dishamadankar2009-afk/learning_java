

import java.util.Scanner;

public class Strings {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//cancatenation
		String firstname = sc.next();
		String lastname = sc.next();
		String fullname = firstname +" "+ lastname;
		
		System.out.println(" your name is : "+ fullname );
		
	}
}
