import java.sql.*;
public class Demojdbc {
    public static void main(String[]args) throws Exception {
        /*
        1.import package
        2.load and register driver
        3.creat connection
        4.creat statment
        5.execute statment
        6.process the result

         */

        String url= "jdbc:postgresql://localhost:5432/demo";
        String uname = "postgres";
        String pass = "1212";
       // String query = "SELECT sname FROM student WHERE sid = 2"; // this statement are used to print individual name
        //String query = "select*from student;"; // thes stetment are used to print all the row
        String queary ="insert into student values (5,'Rohit',80)";

        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);

        System.out.println("Connected to database successfully");
        Statement st=con.createStatement();
        boolean status =st.execute(queary);
        System.out.println(status);


      /*  ResultSet rs =st.executeQuery(query);
        //rs.next();
       // String name=rs.getString("sname");
        //System.out.println("Name of a student is : "+name);

        while (rs.next()){
            System.out.print(rs.getInt(1)+"-");
            System.out.print(rs.getString(2)+"-");
            System.out.print(rs.getInt(3));
            System.out.println();
        }
        con.close();
        System.out.println("Connection closed successfully"); */
    }
}
