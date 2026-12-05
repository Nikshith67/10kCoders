package com.project.operatorsdemo;

public class logicaloperators {
	public static void main(String[] args) {
		
		int a = 7;
		int b = 17;
		
		System.out.println(a>b && b<a);
		System.out.println(a<b || b>a);
		System.out.println(!(b<a));
	}
}
