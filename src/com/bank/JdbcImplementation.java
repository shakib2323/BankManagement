package com.bank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JdbcImplementation {
    
	String driver="oracle.jdbc.OracleDriver";
	String dburl="jdbc:oracle:thin:@localhost:1521:xe";
	String dbname="system";
	String dbpwd="shakib";
	
	Connection connect()
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(dburl,dbname,dbpwd);
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	public void InserteduserInfo() 
	{
		
		System.out.println("---------------------------------------------------------");
		BankAccsg ba=new BankAccsg();
		
		try
		{
			System.out.println("Name: "+ba.getAccHName());
			System.out.println("PassWord: "+ba.getUserPassword());
			System.out.println("Mobnum "+ba.getUserMob());
			System.out.println("Account: "+BankImplementation.RealAccc);
			System.out.println("Amount: "+ba.getAccBalance());
			Connection con=connect();
			PreparedStatement ps=con.prepareStatement("Insert into bank values(?,?,?,?,?)");
			ps.setString(1, ba.getAccHName());
			ps.setString(2, ba.getUserPassword());
			ps.setString(3, ba.getUserMob());
			ps.setString(4, BankImplementation.RealAccc);
			ps.setDouble(5, ba.getAccBalance());
			int rowCount=ps.executeUpdate();
			if(rowCount>0)
			{
				System.out.println("Data Inserted");
			}else
				System.out.println("Data not Inserted");
		
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
