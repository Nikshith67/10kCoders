package com.project.decisionstatement;
import java.util.*;
public class statement3 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int day = sc.nextInt();						//Days in a week
		
		switch(day) {
		case 1: System.out.println("Monday");
		break;
		
		case 2: System.out.println("Tuesday");
		break;
		
		case 3: System.out.println("Wednesday");
		break;
		
		case 4: System.out.println("Thursday");
		break;
		
		case 5: System.out.println("Friday");
		break;
		
		case 6: System.out.println("Saturday");
		break;
		
		case 7: System.out.println("SUNday");
		break;
		
		default :
			System.out.println("Invalid Day");
		}
		
		System.out.println("Enter a number to switch a traffic light: ");
		int signal=sc.nextInt();
																		//Traffic Lights
		
		switch(signal) {
		case 1: System.out.println("Red: STOP");
		break;
		
		case 2: System.out.println("Yellow: Br ready to go");
		break;
		
		case 3: System.out.println("Green: ---GO---");
		break;
		
		default: System.out.println("YOUR own WAY");
		}
		
		System.out.println("Enter a number to know the Season");
		int month = sc.nextInt();
																	//Seasons by group
		
		switch(month) {
		case 12:
		case 1:
		case 2: 
			System.out.println("Winter");
			break;
			
		case 3:
		case 4:
		case 5:
			System.out.println("Summer");
			break;
			
		case 6:
		case 7:
		case 8:
			System.out.println("Spring");
			break;
			
		case 9:
		case 10:
		case 11:
			System.out.println("Rain");
			break;
			
		default :
			System.out.println("Invalid Month");
			break;
		}
		
	}
}
