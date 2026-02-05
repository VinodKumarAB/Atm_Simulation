package com.atm;

import java.util.Scanner;

public class ATM_Function {
	Scanner s=new Scanner(System.in);
	float balance;
	int pin=7096;
	
	public void pin() {
		System.out.println("Enter your pin:");
	
		int pns=s.nextInt();
		if(pns==pin) {
			System.out.println("Welcome..!");
			Menu();
		}
		else {
			System.out.println("You entered wrong pin :");
			pin();
		}
	}
	private void Menu() {
		System.out.println("Enter your choice:");
		System.out.println("1::Check Balance:");
		System.out.println("2::Deposit Money:");
		System.out.println("3::Withdraw Money:");
		System.out.println("4::Exit:");
		int ch=s.nextInt();
		switch(ch) {
		case 1->{
			checkBalance();
			Menu();
		}
		case 2->{
			depositMoney();
			Menu();
		}
		case 3->{
			withdrawMoney();
			Menu();
		}
		case 4->{
			exit();
			Menu();
		}
		default->{
		System.out.println("choose correct option");
		Menu();
		}
		}
		
	}
	private void exit() {
		// TODO Auto-generated method stub
		System.out.println("are you sure exit (y/n)");
		String str=s.next();
		if(str.equalsIgnoreCase("y")) {
			System.out.println("Thank you visiting");
		}
		else {
			Menu();
			
		}
	}
	private void withdrawMoney() {
		System.out.println("Enter amount to withdraw money");
		float withdraw=s.nextFloat();
		if(withdraw>balance) {
			System.out.println("You have not sufficient fund");
			
		}else{
			balance=withdraw;
			System.out.print("Sucess");
		}
		
	}
	private void depositMoney() {
		System.out.println("Enter amount to deposit money:");
		float amount=s.nextFloat();
		balance+=amount;
		
	}
	private void checkBalance() {
		System.out.println("Your Current balnce::"+balance);
		
	}

}
