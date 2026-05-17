import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBCinsertDemo {
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "@mySQL");
            Statement statement=con.createStatement();
        String query="INSERT INTO student (id,studentname,age) VALUES(2,'raju',20)";
            //ResultSet rs=statement.executeQuery(query);
             int update=statement.executeUpdate(query);
            System.out.println("Inserted "+update+" rows");

        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
