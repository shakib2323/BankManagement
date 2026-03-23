package com.bank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DepositAmount {
   Scanner sc=new Scanner(System.in);
  // int  Tamount;
   void AccToAcc()
   {
	   System.out.println("Transfer Amount Account To Account!!!");
	   try
	   {
		   JdbcImplementation jdbc=new JdbcImplementation();
		   Connection con=jdbc.connect();
		  // con.setAutoCommit(false);
		   String sql="select * from bank where acc_num=? and password=?";
		   PreparedStatement ps=con.prepareStatement(sql);
		   System.out.println("Enter You Account Number");
		   String acc=sc.nextLine().trim();
		   System.out.println("Enter You Password Number");
		   String pas=sc.nextLine().trim();
		   ps.setString(1,acc);
		   ps.setString(2,pas);
		   ResultSet rs=ps.executeQuery();
		   if(!rs.next())
		   {
			   System.out.println("Account not found");
			   return;
		   }
		   String name=rs.getString(1);
		   String phone=rs.getString(3);
		   String Account=rs.getString(4);
		   int balance=rs.getInt(5);
		   System.out.println("1: See your history\n2: continue\n3:Exit");
		   int choice=Integer.parseInt(sc.nextLine());
		   switch(choice)
		   {
		   case 1:
			   ResultSet rs11 = ps.executeQuery();
		   while(rs11.next())
		   {
			   System.out.println("Your Name: "+rs11.getString(1).indent(30));
			   System.out.println("Your Mobile Number: "+rs11.getString(3).indent(30));
			   System.out.println("Your Account Number: "+rs11.getString(4).indent(30));
			   System.out.println("Your Account Balance: "+rs11.getInt(5));
		
		   }
		   break;
		   case 2:
			  if(balance>=1)
			  {
				  String sql1="select * from bank where acc_num=?";
				  PreparedStatement ps1=con.prepareStatement(sql1);
				  System.out.println("Enter Beneficiary Account Number");
				  String Bacc=sc.nextLine().trim();
				  if(Bacc.equals(Account))
				  {
					  System.out.println("Same Account number not allowed");
					  AccToAcc();
				  }
				  ps1.setString(1,Bacc);
				  ResultSet rs1=ps1.executeQuery();
				  while(rs1.next()) {
				  String Bname=rs1.getString(1).indent(50);
				  String Bphone=rs1.getString(3).indent(50);
				  String BAccount=rs1.getString(4).indent(50);
				  int balancee=rs1.getInt(5);
//				  if(BAccount.equals(Bacc))
//				  {
//					  
//				  }else
//				  {
//					  System.out.println();
//				  }
				  System.out.println("Enter Amount");
				  int amount=Integer.parseInt(sc.nextLine());
				  if(balance>=amount)
				  {
					  int Bnewamount=balancee+amount;
					  int Hnewamount=balance-amount;
					  String updSql1 = "UPDATE bank SET amount = ? WHERE acc_num = ?";
					  PreparedStatement ps3=con.prepareStatement(updSql1);
					  ps3.setInt(1,Hnewamount);
					  ps3.setString(2, acc);
					  int rowCount1=ps3.executeUpdate();
					  if(rowCount1>0)
					  {
						  System.out.println("Debited "+amount+" rupess from your account");
					  }else
					  {
						  System.out.println("Transaction Failed!!!");
					  }
					  String updSql = "UPDATE bank SET amount = ? WHERE acc_num = ?";
					  PreparedStatement ps2=con.prepareStatement(updSql);
					  ps2.setInt(1,Bnewamount);
					  ps2.setString(2, Bacc);
					  int rowCount=ps2.executeUpdate();
					  if(rowCount>0)
					  {
						  System.out.println("Amount transferd successfully!!!");
						  AccToAcc();
					  }else
					  {
						  System.out.println("Transaction Failed!!!");
						  AccToAcc();
					  }
				  }else
				  {
					  System.out.println("Enter Valid Amount under your balance");
					  System.exit(0);
				  }
				  }
			  }else
			  {
				  System.out.println("Account balance is not enough");
			  }
			   
			   break;
		   case 3:
			   System.out.println("Thank you!!!");
			   BankMainClass.Main();
			   //System.exit(0);
			   break;
			   default:
				   System.out.println("Please Enter Correct  Number");
				   break;
		   }
		   
	   }catch(Exception e)
	   {
		   e.printStackTrace();
	   }
   }
//   public static void main(String[] args) {
//	new DepositAmount().AccToAcc();
//}
}
