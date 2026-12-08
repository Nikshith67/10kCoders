package com.project.loops;
import java.util.*;
public class demoloop1 {
	public static void main(String[] args) {
		
//		for(int i=1;i<=10;i++) {
//			System.out.println(i);
//		}
		
		for(int n=1;n<=20;n++) {
			System.out.println(n);
		}
		
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();								//Sum of first N number
		
		int sum = 0;
		for(int i=1;i<=n;i++) {
			sum = sum + i;
		}
		System.out.println("The Sum of " + n + " number is a: " + sum);
		
		System.out.println("Enter a number");
		
		int f=sc.nextInt();
		int fac = 1;
		
		for(int i=1;i<=f;i++) {									//Factorial of N
			fac = fac*i;
		}
		System.out.println("The Factorial of " + f + " is a: " + fac);
	}
}
