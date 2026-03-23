package com.bank;
import java.util.*;
public class BankAccsg {
   
	  Scanner sc=new Scanner(System.in);
		
		private static String AccHName;
		private static double AccBalance;
		private static String UserPassword;
		private static String UserMob;
		private static String BankAcc;
//		private double UpdateAcc;
//		private int RealAccount;
		public String getAccHName() {
			return AccHName;
		}
		public void setAccHName(String AccHName) {
			this.AccHName = AccHName;
		}
		public double getAccBalance() {
			return AccBalance;
		}
		public void setAccBalance(Double AccBalance) {
			this.AccBalance = AccBalance;
			if(AccBalance<500)
			{
				System.out.println("Please Enter atleast 500 rupees");
				AccBalance=Double.parseDouble(sc.nextLine());
			
			}
		}
		public String getUserPassword() {
			return UserPassword;
		}
		public void setUserPassword(String UserPassword) {
			this.UserPassword = UserPassword;
		}
		public String getUserMob() {
			return UserMob;
		}
		public void setUserMob(String UserMob) {
			this.UserMob = UserMob;
		}
		public String getBankAcc() {
			
			  Random random = new Random();
		      char[] digits = BankAcc.toCharArray();
		      for(int i=0; i<4; i++) {
		            int pos = random.nextInt(digits.length-2);
		            char newDigit = (char) ('0' + random.nextInt(10)); 
		            digits[pos] = newDigit;
		        }

		        String newAccNum = new String(digits);
		        if(newAccNum.length()<=11)
		        {
		        	System.out.println("Please enter Atleast Twelve numbers");
		        	
		        	return "Go to Home";
		        }else
		        {
		        	  return newAccNum;
		        }
		}
		
		public void setBankAcc(String BankAcc) {
			this.BankAcc = BankAcc;
		}
}
