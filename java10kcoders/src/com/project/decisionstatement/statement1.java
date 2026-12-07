package com.project.decisionstatement;

public class statement1 {
	public static void main(String[] args) {
		int age= 82;
		
		if(age == 18) {
			System.out.println("Eligible for voting ");
		} else if(age >= 65){
			System.out.println("Seniors voting");
		} else {
			System.out.println("kids can't vote");
		}
	}
}
