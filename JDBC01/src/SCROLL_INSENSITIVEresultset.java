import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class SCROLL_INSENSITIVEresultset{
    public static void main(String[] args) {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "@mySQL");
        Statement statement=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
        String query="select * from student";
        ResultSet rs=statement.executeQuery(query);

        System.out.println(".......scroll insensitive , read only........");
        rs.last();
        System.out.println("last row "+rs.getString("studentname"));
        rs.absolute(2);
        System.out.println("row no 2 "+rs.getString("studentname"));



    } catch (Exception e){
        e.printStackTrace();
    }
   }
}
