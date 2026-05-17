import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class insertusingPREPAREDsstatement {
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "@mySQL");

            String query="INSERT INTO student (id,studentname,age) VALUES(?,?,?)";
            PreparedStatement pst=con.prepareStatement(query);
            // Taking input from user and putting it as values new INSERT Row
            Scanner input=new Scanner(System.in);
            System.out.println("Enter Student ID");
            int id= input.nextInt();
            System.out.println("Enter Student Name");
            String studentName=input.next();
            System.out.println("Enter Student Age");
            int age=input.nextInt();

            pst.setInt(1,id);
            pst.setString(2,"studentName");
            pst.setInt(3,age);

            pst.executeUpdate(query);

            pst.setInt(1,5);
            pst.setString(2,"Ankit");
            pst.setInt(3,22);

            pst.executeUpdate(query);

            System.out.println("<--Multiple Rows Inserted--> ");


        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
