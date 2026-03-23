package com.bank;

import java.util.Scanner;

public class BankMainClass extends BankImplementation
{
   public static void Main()throws Exception
   {
	   Scanner sc=new Scanner(System.in);
			BankImplementation aobj=new BankImplementation();
			System.out.println("\n===================Welcome to==========================\n");
			String head="\n=====================ScorZinq Bank===========================\n";
			 for (int i = 0; i < head.length(); i++)
			 {
		            System.out.print(head.charAt(i));
		            try 
		            {
		                Thread.sleep(50); 
		            } catch (Exception e)
		            {
		                e.printStackTrace();
		            }
		     }
			System.out.println("\n=============---------->>1: Open New Bank Account\n=============---------->>2: Transfer and Widrow Amount\n=============---------->>3: Transfer Amount Acc To Acc\n=============---------->>3:Exit");
			int choice=Integer.parseInt(sc.nextLine());
			switch(choice)
			{
			case 1:
			   aobj.Bankacc();
			   break;
			case 2:
				aobj.login();
				break;
			case 3:
				new DepositAmount().AccToAcc();
				break;
			case 4:
				System.out.println("Thank You!!!");
				System.exit(0);
				break;
		    default:
				System.out.println("Please enter correct number");
				Main();
			}
			sc.close();
   }
	   
	public static void main(String[] args) throws Exception
	{
	       
          BankMainClass.Main();
}}