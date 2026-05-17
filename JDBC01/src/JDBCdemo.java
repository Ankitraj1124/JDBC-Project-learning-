import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
//1'load the Driver
//2.get connection from DB
//3.create statement
//4.Execute query

public class JDBCdemo {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "@mySQL");
            Statement statement=con.createStatement();
            String query="select * from student";
            ResultSet rs=statement.executeQuery(query);

            System.out.println("........only forward printing , read Data........");
            while (rs.next()) {
                System.out.println(rs.getInt("id")+"/" +rs.getString("studentname")+"/ " + rs.getInt("age"));
            }


        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
