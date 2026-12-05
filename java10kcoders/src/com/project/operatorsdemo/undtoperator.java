package com.project.operatorsdemo;
import java.util.*;
public class undtoperator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int p = 77;
		
		System.out.println(++p);
		System.out.println(--p);
		System.out.println(p--);
		System.out.println(p++);
		
		
		//Ternary Opeartor
		
		int marks = 85;			//ex1
		
		String result = (marks>75) ? "Distinction" : "Average";
		
		System.out.println(result);
		
		String movie = sc.nextLine();   //ex2
		
		String show = movie.equals("Doom") ? "Avengers Doomsday" : "Veree movie";
		
		System.out.println(show);
		
	}
}
