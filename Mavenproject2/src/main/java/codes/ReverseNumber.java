package codes;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("The number to reverse: ");
		 Scanner s = new Scanner(System.in);
	        int a = s.nextInt();
		int reverse=0;
		int remainder;
		while(a>0){
			remainder=a%10;
			reverse=(reverse*10)+remainder;
			a=a/10;
		}
		System.out.println("Reversed Number is: "+reverse);
	}
}
