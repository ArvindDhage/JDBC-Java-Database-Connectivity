import java.sql.*;
import java.util.Scanner;
public class Stdinfo {
    public static void main(String[] args)throws Exception{
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Id of student : ");
        int sid=sc.nextInt();
        System.out.println("Enter the Name  of student : ");
        String sname=sc.next();
        System.out.println("Enter the  Marks student : ");
        int marks=sc.nextInt();

        String url= "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "1212";
        String query = "INSERT INTO student VALUES ("
                + sid + ", '"
                + sname + "', "
                + marks + ")";
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);

        System.out.println("Connected to database successfully");
        Statement st=con.createStatement();
        boolean status =st.execute(query);
        System.out.println(status);
    }
}
