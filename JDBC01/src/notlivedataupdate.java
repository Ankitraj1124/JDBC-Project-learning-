import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class notlivedataupdate {
    public static void main(String[] args) {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "@mySQL");
        Statement statement=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
        String query="select * from student";
        ResultSet rs=statement.executeQuery(query);

        System.out.println(".........fetch data is not live update.......");
        Thread.sleep(1000);
        rs.beforeFirst();
        while (rs.next()) {
            System.out.println(rs.getInt("id")+"/" +
                    rs.getString("studentname")+"/ " +
                    rs.getInt("age"));
        }
        // con.close();
    } catch (Exception e){
        e.printStackTrace();
    }
}
}
