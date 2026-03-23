package com.bank;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
public class BankImplementation extends  BankAccsg
{

	
	    
		 public static String RealAccc;
		 private double bal;
		 BankAccsg baccount=new BankAccsg();
		 JdbcImplementation jdc=new JdbcImplementation();
		 
		void Bankacc() throws Exception
		{
		System.out.println("\n==========Create New Bank Account Number==========\n");
		Scanner sc=new Scanner(System.in);
		BankAccsg baccount=new BankAccsg();
		System.out.println("Enter Your  Name");
		String AccHName=sc.nextLine().trim();
		baccount.setAccHName(AccHName);
		System.out.println("====================================================");
		System.out.println("Enter your password");
		String password=sc.nextLine().trim();
		baccount.setUserPassword(password);
		System.out.println("====================================================");
		System.out.println("Enter Your  Mob..No");
		String Mobnum=sc.nextLine().trim();
		baccount.setUserMob(Mobnum);
		System.out.println("====================================================");
		System.out.println("Choose a Above 12-Digit Account Number According to you 🤣🤣🤣");
		String Accountnumber=sc.nextLine().trim();
	    baccount.setBankAcc(Accountnumber);
	    RealAccc=baccount.getBankAcc();
	    System.out.println("====================================================");
	    System.out.println("Please Enter Atleast 500 rupees");
	    double ball=Double.parseDouble(sc.nextLine());
	    baccount.setAccBalance(ball);
	    System.out.println("====================================================");
	    System.out.println("====================================================");
	    System.out.println("Bank Account Number Is: "+RealAccc);
	    System.out.println("====================================================");
	    System.out.println("====================================================");
	    System.out.println("Account Succesfully Created");
	    jdc.InserteduserInfo();
	    System.out.println("====================================================");
	    BankMainClass ma=new BankMainClass();
	    ma.Main();
		}
		
		
		void login()throws Exception
		{
			System.out.println("===========================\n");
	    
	    Connection con=jdc.connect();
		String sql="select *from bank where password=? and acc_num=? ";
		
		PreparedStatement ps=con.prepareStatement(sql);
//		ps.setString(1,baccount.getUserPassword());
//		ps.setString(2, baccount.getBankAcc());
		System.out.println("Please enter your name");
		String name=sc.nextLine().trim();
		System.out.println("Please Enter Your Password");
		String password1=sc.nextLine().trim();
		System.out.println("Please Enter Your Account Number");
		String Accountnum=sc.nextLine().trim();
		ps.setString(1,password1);
		ps.setString(2, Accountnum);
//		ResultSet rs=ps.executeQuery();
////		System.out.println("Please enter your name");
////		String name=sc.nextLine();
////		if(name.equals(baccount.getAccHName()))
//		if(rs.getString(1).equals(name))
//		{
//			System.out.println("User Found");
//			System.out.println("====================================================");
//		}else {
//			System.out.println("User Not Found");
//			System.out.println("====================================================");
//			return;
//		}
////		System.out.println("Please Enter Your Password");
////		String password1=sc.nextLine();
//		//if(password1.equals(baccount.getUserPassword()))
//		if(rs.getString(2).equals(password1))
//		{
//			System.out.println("Password Matched");
//			System.out.println("====================================================");
//		}else
//			{
//			System.out.println("Password not found");
//			System.out.println("====================================================");
//		    return;
//		    }
////		System.out.println("Please Enter Your Mobile Number");
////		String Mobilenum=sc.nextLine();
//////		if(Mobilenum.equals(baccount.getUserMob()))
////		if(rs.getString(3).equals( Mobilenum))
////		{
////			System.out.println("Mobile Number Matched");
////			System.out.println("====================================================");
////		}else
////			{
////			System.out.println("Mobile Number Not found");
////			System.out.println("====================================================");
////		    return;
////		    }
////		System.out.println("Please Enter Your Account Number");
////		String Accountnum=sc.nextLine();
////		if(Accountnum.equals(RealAccc))
////		{
////			System.out.println("Account Matched");
////			System.out.println("====================================================");
////		}
//		if (rs.getString(3).equals(Accountnum))
//		{
//			System.out.println("Account Matched");
//			System.out.println("====================================================");
//	}
//
//		else
//			{System.out.println("Account Not found");
//			System.out.println("====================================================");
//		    return;
//		    }
		
		ResultSet rs = ps.executeQuery();
		try 
		{
            if (!rs.next())
            {
                System.out.println("User Not Found or wrong credentials");
                System.out.println("====================================================");
                return;
            }

          
            String dbName = rs.getString(1);      
            String dbPassword = rs.getString(2);    
            String dbAccNum = rs.getString(4);       

            if (dbName != null && dbName.equals(name))
            {
                System.out.println("User Found");
            } else
            {
                System.out.println("User Found but name mismatch");
            }
            System.out.println("====================================================");

            
            if (dbPassword != null && dbPassword.equals(password1))
            {
                System.out.println("Password Matched");
            } else 
            {
                System.out.println("Password not matched");
                return;
            }
            System.out.println("====================================================");

            if (dbAccNum != null && dbAccNum.equals(Accountnum)) {
                System.out.println("Account Matched");
            } else {
                System.out.println("Account Not found");
                return;
            }
            System.out.println("====================================================");
		}catch(Exception e)
		{
			e.printStackTrace();
		}
  
		System.out.println("Account Holder Name Is: "+rs.getString(1).indent(30));
		System.out.println("Your Mobile Number Is: "+rs.getString(3).indent(30));
		System.out.println("Bank Account Number Is: "+rs.getString(4).indent(30));
		System.out.println("Total Balance: "+rs.getInt(5)+" Rupees\n");
        //new JdbcImplementation().InserteduserInfo();
		System.out.println("====================================================");
		bal= baccount.getAccBalance();
		
//		System.out.println("For Deposit Press-1,For Widrow Press-2,For ExitPress-3");
//		  int DWE=Integer.parseInt(sc.nextLine());
//		System.out.println("====================================================");
//		//if(baccount.getAccBalance()>1)
//		
//		if ((rs.getInt(5)) >= 1)
//		{ UpdateBankBalance update=new UpdateBankBalance();
//			String sql1="UPDATE bank  SET Amount = ?  WHERE acc_num = ?";
//			Connection con1=jdc.connect();
//			PreparedStatement ps1=con1.prepareStatement(sql1);
//			switch(DWE)
//			{
//			case 1:
//				System.out.println("Please Your Account Number");
//				String oldacc=sc.nextLine();
//				ps1.setString(2, oldacc);
//				System.out.println("====================================================");
////				if(oldacc.equals(RealAccc))
//				if(oldacc.equals(rs.getString(4)))
//				{
//					System.out.println("Please Enter Amount");
//					double newamount=Double.parseDouble(sc.nextLine());
//					
////					baccount.setAccBalance(newamount);
//					update.setAccBalance(rs.getDouble(1)+newamount);
//					int rowCount=ps1.executeUpdate();
//					if(rowCount>0)
//					{
//						System.out.println("Balance Updated");
//					}else
//					{
//						System.out.println("Balance not Updated");
//					}
//					System.out.println("Total Balance: "+(/*baccount.getAccBalance()rs.getDouble(5)+bal)*/rs.getDouble(4)+newamount)+" Rupees\n");
//					System.out.println("====================================================");
//				}else {
//					System.out.println("Please Enter Valid Account Number");
//					System.out.println("====================================================");
//				}
//				break;
//			case 2:
//				System.out.println("Please Your Account Number");
//				System.out.println("====================================================");
//				String oldacc1=sc.nextLine();
//				//if(oldacc1.equals(RealAccc))
//				ps1.setString(2, oldacc1);
//				if(oldacc1.equals(rs.getString(4)))
//				{
//					System.out.println("Please Enter Amount");
//					double newamount=Double.parseDouble(sc.nextLine());
////					bal=(bal-newamount);
//					bal=(rs.getDouble(1)-newamount);
//					update.setAccBalance(rs.getDouble(5)-newamount);
//					int rowCount=ps1.executeUpdate();
//					if(rowCount>0)
//					{
//						System.out.println("Balance Updated");
//					}else
//					{
//						System.out.println("Balance not Updated");
//					}
//					baccount.setAccBalance(bal);
//					System.out.println("Total Balance: "+/*bal*/(rs.getDouble(4)-newamount)+" Rupees\n");
//					System.out.println("====================================================");
//					System.out.println("For Exit Press-3\nFor Deposit-1");
//					DWE=Integer.parseInt(sc.nextLine());
//					
//				}else {
//					System.out.println("Please Enter Valid Account Number");
//					System.out.println("====================================================");
//				}
//				break;
//			case 3:
//				System.out.println("Thank You");
//				return;
//			}
//			}
		System.out.println(">>>>>>>>>>>>>>>>>For Deposit Press-1\n >>>>>>>>>>>>>>>>>For Withdraw Press-2\n>>>>>>>>>>>>>>>>>For Exit Press-3");
		int DWE = Integer.parseInt(sc.nextLine().trim());
		System.out.println("====================================================");

		String sql1 = "SELECT cname, password, mobile_num, acc_num, amount FROM bank WHERE acc_num = ?";

		System.out.println("Please Enter Your Account Number");
		String accountInput = sc.nextLine().trim();
		Connection con1 = jdc.connect();
		PreparedStatement ps1 = con1.prepareStatement(sql1);
		try {

		    con1.setAutoCommit(false); 
		    ps1.setString(1, accountInput);

		    try (ResultSet rs1 = ps1.executeQuery()) {
		        if (!rs1.next()) {
		            System.out.println("Account not found");
		            System.out.println("====================================================");
		            return;
		        }
		        double currentAmount = rs1.getDouble("amount");
		        System.out.println("Current balance: " + currentAmount);

		        switch (DWE)
		        {
		            case 1: 
		                System.out.println("Please Enter Deposit Amount:");
		                double depositAmt = Double.parseDouble(sc.nextLine().trim());
		                if (depositAmt <= 0) {
		                    System.out.println("Invalid amount");
		                    return;
		                }
		                double newBalanceDeposit = currentAmount + depositAmt;

		                String updSql = "UPDATE bank SET amount = ? WHERE acc_num = ?";
		                try (PreparedStatement psUpd = con1.prepareStatement(updSql)) {
		                    psUpd.setDouble(1, newBalanceDeposit);
		                    psUpd.setString(2, accountInput);
		                    int rowCount = psUpd.executeUpdate();
		                    if (rowCount > 0) {
		                        con1.commit();
		                        System.out.println("Balance Updated");
		                        System.out.println("Total Balance: " + newBalanceDeposit + " Rupees\n");
		                        System.out.println("\n=========================================\n");
		                        BankMainClass.Main();
		                    } else {
		                        System.out.println("Balance not Updated");
		                    }
		                }
		                break;

		            case 2: // Withdraw
		                System.out.println("Please Enter Withdraw Amount:");
		                double withdrawAmt = Double.parseDouble(sc.nextLine().trim());
		                if (withdrawAmt <= 0) {
		                    System.out.println("Invalid amount");
		                    return;
		                }
		                if (currentAmount < withdrawAmt) {
		                    System.out.println("Insufficient balance");
		                    return;
		                }
		                double newBalanceWithdraw = currentAmount - withdrawAmt;

		                String updSql2 = "UPDATE bank SET amount = ? WHERE acc_num = ?";
		                try (PreparedStatement psUpd = con1.prepareStatement(updSql2)) {
		                    psUpd.setDouble(1, newBalanceWithdraw);
		                    psUpd.setString(2, accountInput);
		                    int rowCount = psUpd.executeUpdate();
		                    if (rowCount > 0) {
		                        con1.commit();
		                        System.out.println("Balance Updated");
		                        System.out.println("Total Balance: " + newBalanceWithdraw + " Rupees\n");
		                        System.out.println("\n===============================================\n");
		                        BankMainClass.Main();
		                    } else {
		                        System.out.println("Balance not Updated");
		                    }
		                }
		                break;

		            case 3:
		                System.out.println("Thank You");
		                return;

		            default:
		                System.out.println("Invalid option");
		        }
		    }
		}catch(Exception e)
		{
			e.printStackTrace();
		}

		System.out.println("====================================================");

	}
			
	}



