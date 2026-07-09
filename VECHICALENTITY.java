package javajdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;

public class VECHICALENTITY {

	public static void main(String[] args) {
		 String url = "jdbc:mysql://localhost:3306/VEHICLE_ENTITY";
         String username = "root";
         String password = "2233";
         Scanner scan = new Scanner(System.in);
         
         try {

             Connection con = DriverManager.getConnection(url, username, password);
             System.out.println("Connection created");
             int choice;
             
             do {
            	  System.out.println("VEHICLE MENU");
                  System.out.println("1. Insert");
                  System.out.println("2. Display All Vehicles");
                  System.out.println("3. Display By ID");
                  System.out.println("4. Display By Make");
                  System.out.println("5. Update Model");
                  System.out.println("6. Delete");
                  System.out.println("0. Exit");
                  System.out.print("Enter your choice: ");
                  

                  choice = scan.nextInt();
                  
             switch(choice){
            	 case 1:
            		 System.out.print("Enter ID: ");
                     int id = scan.nextInt();

                     System.out.print("Enter Year: ");
                     int year = scan.nextInt();
                     scan.nextLine();

                     System.out.print("Enter Model: ");
                     String model = scan.nextLine();

                     System.out.print("Enter Make: ");
                     String make = scan.nextLine();
            	 
                     String q="INSERT INTO VEHICLE VALUES(?,?,?,?)";
                     PreparedStatement pst1 = con.prepareStatement(q);
                     pst1.setInt(1,id);
                     pst1.setInt(2, year);
                     pst1.setString(3, model);
                     pst1.setString(4, make);
                     
                     int rows=pst1.executeUpdate();
                     
                     System.out.println("Insert successfully "+rows);
                     pst1.close();
                     break;
                     
            	 case 2:
            	
                     
                     String query = "SELECT * FROM VEHICLE";

                     Statement pst2 = con.createStatement();

                     
                     ResultSet rs2 = pst2.executeQuery(query);
                     
                     while (rs2.next()) {

                         System.out.println(
                                 rs2.getInt("ID") + " " +
                                 rs2.getInt("YEAR") + " " +
                                 rs2.getString("MODEL") + " " +
                                 rs2.getString("MAKE"));
                     }

                     pst2.close();
                     break;
                     
            	 case 3:
            		 System.out.print("Enter ID: ");
                     int id2 = scan.nextInt();
                     
                     String query1 = "SELECT * FROM VEHICLE WHERE ID=?";

                     PreparedStatement pst = con.prepareStatement(query1);

                     
                     pst.setInt(1,id2);
                     
                     ResultSet rs3 = pst.executeQuery();
                     
                     while (rs3.next()) {

                         System.out.println(
                                 rs3.getInt("ID") + " " +
                                 rs3.getInt("YEAR") + " " +
                                rs3.getString("MODEL") + " " +
                                 rs3.getString("MAKE"));
                     }

                     pst.close();
                     break;
                     
            	 case 4:
            		 scan.nextLine();
            		 System.out.print("Enter MAKE: ");
                     String id3 = scan.nextLine();
                     
                     String query2 = "SELECT * FROM VEHICLE WHERE MAKE=?";

                     PreparedStatement pst3 = con.prepareStatement(query2);

                     
                     pst3.setString(1,id3);
                     
                     ResultSet rs4 = pst3.executeQuery();
                     
                     while (rs4.next()) {

                         System.out.println(
                                 rs4.getInt("ID") + " " +
                                 rs4.getInt("YEAR") + " " +
                                 rs4.getString("MODEL") + " " +
                                 rs4.getString("MAKE"));
                     }

                     pst3.close();
                     break;
                     
            	 case 5:
            		 scan.nextLine();

                     System.out.print("Enter New Model: ");
                     String newModel = scan.nextLine();

                     System.out.print("Enter ID: ");
                     int updateId = scan.nextInt();
                     
                     String query3="UPDATE VEHICLE SET MODEL=? WHERE ID=?";
                     PreparedStatement pst4 = con.prepareStatement(query3);
                   
                     pst4.setString(1, newModel);
                     pst4.setInt(2, updateId);
                     
                     int rows1=pst4.executeUpdate();
                     
                     System.out.println("Insert successfully "+rows1);
                     pst4.close();
                     break;
                     
            	 case 6:
            		  System.out.print("Enter ID: ");
                      int deleteId = scan.nextInt();
                      

                      String query4="DELETE FROM VEHICLE WHERE ID =?";
                      PreparedStatement pst5 = con.prepareStatement(query4);
                    
                      
                      pst5.setInt(1, deleteId);
                      
                      int rows2=pst5.executeUpdate();
                      
                      System.out.println("Insert successfully "+rows2);
                      pst5.close();
                      break;
                     
            		 
             }
             }
             while(choice!=0);

            
             con.close();

         } catch (SQLException e) {
             e.printStackTrace();
         }

	}

	

}
