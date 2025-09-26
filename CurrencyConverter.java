package com.currencyConverter;
import java.util.*;
public class CurrencyConverter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome to YYY Currency Converter");
		System.out.println("Currency Available USD,INR,JPN YEN,KRW WON,GBP,KWD,BHD");
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the base currency(in Capital's): ");
		String base= sc.next().toUpperCase();
		System.out.println("enter the target currency(in Capital's): ");
		String target= sc.next().toUpperCase();
		System.out.println("Enter the amount:");
		double amt=sc.nextDouble();
		double baseRate=0.0;
		double targetRate=0.0;
		
		switch(base) {
		case "USD":
			baseRate=1.0;
			break;
		case "INR":
			baseRate=88.69;
			break;
		case "JPN YEN":
			baseRate=149.75;
			break;
		case "KRW WON":
			baseRate=1410.00;
			break;
		case "GBP":
			baseRate=0.77;
			break;
		case "KWD":
			baseRate=0.3056;
			break;
		case "BHD":
			baseRate=0.3763;
			break;
		default:
			System.out.println("Invalid base currency");
			
		}
		
		switch(target) {
		case "USD":
			targetRate=1.0;
			break;
		case "INR":
			targetRate=88.69;
			break;
		case "JPN YEN":
			targetRate=149.75;
			break;
		case "KRW WON":
			targetRate=1410.00;
			break;
		case "GBP":
			targetRate=0.77;
			break;
		case "KWD":
			targetRate=0.3056;
			break;
		case "BHD":
			targetRate=0.3763;
			break;
		default:
			System.out.println("Invalid target currency");
			
		}
		double res=amt*targetRate/baseRate;
		System.out.println("base amount is "+baseRate+" "+base);
		System.out.println("After conversion");
		System.out.println("target amount is "+res+" "+target);
	}

}
