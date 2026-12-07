package com.project.decisionstatement;
import java.util.*;
public class taskment {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();         //even nd odd
		
		if(num % 2 == 0) {			
			System.out.println(num + " is a Even number");
		} else {
			System.out.println(num + " is a odd number");
		}
	
		int a = sc.nextInt();			//Largest of 3 numbers
		int b = sc.nextInt();
		int c = sc.nextInt();
		
		if(a > b) {
			System.out.println(a + " is Largest number");
		} else if(b > c) {
		System.out.println(b + " is a Largest number");
		} else {
			System.out.println(c + " is a Largest number");
		}
		
		int marks = sc.nextInt();			//5 band (conditions)
		
		if(marks >=90) {
			System.out.println("A grade");
		} else if(marks >=80) {
			System.out.println("B grade");
		} else if(marks >=70) {
			System.out.println("C grade");
		} else if(marks >=60) {
			System.out.println("D grade");
		} else if(marks <= 35) {
			System.out.println("Failed");
		} else {
			System.out.println("Wrong Input,  please enter ur marks");
		}
		
		int k = sc.nextInt();
		int l = sc.nextInt();						//calculator by a code
		int code = sc.nextInt();
		
		if(code == 1) {
			System.out.println("addition: " + k + l );
		} else if(code == 2) {
			System.out.println( k - l + "<: subtracts");
		} else if(code == 3) {
			System.out.println("multiplies " + k * l);
		} else if(code == 4) {
			System.out.println("divides: " + k / l);
		} else if(code == 5) {
			System.out.println("modules: " + k % l);
		} else {
			System.out.println("Please enter a correct operator");
		}
		
	}
}
