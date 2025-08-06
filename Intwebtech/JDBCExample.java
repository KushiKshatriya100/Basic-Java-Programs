// import java.sql.*;
// class JDBCExample{
//     public static void main(String args[]){
//         String url = "jdbc:mysql://localhost:3306//jdbcdata";
//         String userName = "root";
//         String password = "root";
//         String query = "create table Student ( SID int(40), Sname varchar(255) , RollNo int(20))";
//         try{
//             Class.forName("com.mysql.cj.jdbc.Driver");
//             Connection c = DriverManager.getConnection(url, userName, password);
//             Statement st = c.createStatement();
//             int count = st.executeUpdate(query);
//             System.out.println("Number of rows affected by this query: " + count);
//             st.close();
//             c.close();
//         System.out.println("Connection closed.");
//         }
//         catch(ClassNotFoundException cf){
//             System.out.println(cf.getMessage());
//         }
//         catch(SQLException se){
//             System.out.println(se.getMessage());
//         }
//     }
// }

// Java program to implement a simple JDBC application
import java.sql.*;

public class JDBCExample {
    public static void main(String[] args)
    {
        // Database URL, username, and password

        // Replace with your database name
        String url
            = "jdbc:mysql://localhost:3306/jdbcdata";

        // Replace with your MySQL username
        String username = "root";

        // Replace with your MySQL password
        String password = "root";

        // Updated query syntax for modern databases
        // String query
        //     = "INSERT INTO students (id, name) VALUES (109, 'bhatt')";
        String query = "create table Student ( SID int(40), Sname varchar(255) , RollNo int(20))";

        // Establish JDBC Connection
        try {
          
            // Load Type-4 Driver
            // MySQL Type-4 driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection c = DriverManager.getConnection(
                url, username, password);

            // Create a statement
            Statement st = c.createStatement();

            // Execute the query
            int count = st.executeUpdate(query);
            System.out.println(
                "Number of rows affected by this query: "
                + count);

            // Close the connection
            st.close();
            c.close();
            System.out.println("Connection closed.");
        }
        catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: "
                               + e.getMessage());
        }
        catch (SQLException e) {
            System.err.println("SQL Error: "
                               + e.getMessage());
        }
    }
}
