package com.capg.controller;

import java.util.Scanner;

import com.capg.service.BankService;

public class BankController {

	public static void main(String[] args) {

		boolean condition = true;
		BankService service = new BankService();
		System.out.println("1.Create your Account.\n2.Show your Balance.\n3.Deposit Money.\n4.Withdraw Money.\n5.Fund Transfer.\n6.Print Transaction.\n7.Exit");
		while(condition) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Choose an option : ");
			int opt = sc.nextInt();
			switch(opt) {
			case 1:
				System.out.println("Enter your accountNumber");
				int accNo = sc.nextInt();
				System.out.println("Enter your name");
				sc.nextLine();
				String name = sc.nextLine();
				
				System.out.println("Enter your balance");
				double balance = sc.nextDouble();
				System.out.println("Enter your phone number");
				Long phoneNumber = sc.nextLong();
				System.out.println(name+balance+">>>");
				service.addAccount(accNo, name, balance,phoneNumber);
				
				break;
			case 2:
				System.out.println("Enter accNo to show balance");
				accNo = sc.nextInt();
				service.showAccount(accNo);
				break;
			case 3:
				System.out.println("Enter accNo to deposit money");
				accNo = sc.nextInt();
				System.out.println("Enter the amount to deposit");
				double money = sc.nextDouble();
				service.depositeMoney(accNo, money);
				break;
			case 4:
				System.out.println("Enter accNo to withdraw money");
				accNo = sc.nextInt();
				System.out.println("Enter the amount to withdraw");
				money = sc.nextDouble();
				service.withdrawMoney(accNo, money);
				break;
			case 5:
				System.out.println("Enter acc 1 to transfer from");
				int accN1 = sc.nextInt();
				System.out.println("Enter acc 2 to deposit");
				int accn2 = sc.nextInt();
				money = sc.nextDouble();
				service.transferMoney(accN1, accn2, money);
				break;
			case 6:
				service.viewAllTransactions();
				break;
			case 7:
				condition = false;
				System.out.print("Exiting!! the programme");
				break;
			default:
//				condition = false;
				System.out.println("Invalid input !! errrhhh");
				System.out.println("Want choose again ? Y/N");
				String choose = sc.next().toLowerCase();
				if(choose.contains("y")) {
					System.out.println("Choose something between 1 - 7");
				}
				else {
					System.out.println("Bye bye!!");
					condition = false;
				}
				
			}
		}
		
		//my old transactions 
		//Taking user Input;
//		String name = "Jahnavhi";
//		int accountNumber = 123;
//		double balance = 10000;
//		long mobileNumber = 9822883322L;
//		
//		BankService services = new BankService();
//		services.addAccount(accountNumber, name, balance, mobileNumber);
//		services.addAccount(124, "Noomratha", 98324, 8847220033L);
//		services.showAccount(accountNumber);
//		services.showAccount(124);
//		services.depositeMoney(123, 10000);
//		services.withdrawMoney(123, 8000);
//		services.showAccount(123);
//		services.transferMoney(123, 124, 200);
		
		
		
	}

}
