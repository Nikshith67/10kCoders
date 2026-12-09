package com.project.loops;

public class patterendemo {
	public static void main(String[] args) {
		
//		for(int i=5;i>=1;i--) {									//Reverse Triangle
//			for(int k=1;k<=i;k++) {
//				System.out.print("*");
//			}
//			System.out.println(" ");
//		}
		
//		for(int m=1;m<=5;m++) {									//Normal Triangle
//			for(int n=1;n<=m;n++) {
//				System.out.print("*");
//			}
//			System.out.println(" ");
//		}
		
//		for(int r=1;r<=5;r++) {
//			for(int s=5;s>r;s--) {							//Triangle Pattern
//				System.out.print(" ");
//			}
//			for(int t=1;t<=r;t++) {
//				System.out.print("* ");
//			}
//			System.out.println(" ");
//		}
		
//		for(int a=5;a>=1;a--) {
//			for(int b=5;b>a;b--) {							//Reverse Triangle
//				System.out.print(" ");
//			}
//			for(int c=1;c<=a;c++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
		
		for(int row=1;row<=5;row++ ) {
			for(int col=1;col<=5;col++) {								//Hollow Square
				if(row == 1 || row == 5 || col == 1 || col == 5) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
}
