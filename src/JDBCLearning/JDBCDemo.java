package JDBCLearning;
import java.sql.*;
import java.util.Scanner;

public class JDBCDemo {
    public static void main(String[] args) throws Exception {
//        selectQuery();
//        insertQuery();
//        insertUsingPst();
//        deleteQuery();
        updateQuery();
    }


    public static void selectQuery() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college";
        String userName = "root";
        String password = "root";

        String selectQuery = "select * from studentdata";

        Connection con = DriverManager.getConnection(url, userName, password);

        Statement st = con.createStatement();
        // Select - DQL
        // Execute Query -> used for select and it return ResultSet
        ResultSet rs = st.executeQuery(selectQuery);
        while(rs.next()) {
            System.out.println("Id: " + rs.getString(1));
            System.out.println("Name: " + rs.getString(2));
            System.out.println("Department: " + rs.getString(3));
            System.out.println("Fees: " + rs.getDouble(4));
            System.out.println("Date Of Joining: " + rs.getDate(5));
            System.out.println("--------------------------------------");
        }
        con.close();
    }

    public static void insertQuery() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college";
        String userName = "root";
        String password = "root";
        String insertQuery = "insert into studentdata values(5, 'priya', 'BA', 15.590, '1996-09-01')";

        Connection con = DriverManager.getConnection(url, userName, password);

        Statement st = con.createStatement();

        // Insert - DML
        // executeUpdate - Used for insert value and it returns int
        int rows = st.executeUpdate(insertQuery);
        System.out.println(rows + " rows affected");
    }

    public static void insertUsingPst() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college";
        String userName = "root";
        String password = "root";
        String insertQuery = "insert into studentdata values(?, ?, ?, ?, ?)";
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter id: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.print("Enter department: ");
        String dept = sc.next();
        System.out.print("Enter fees: ");
        double fees = sc.nextDouble();
        System.out.print("Enter date: ");
        String date = sc.next();

        Connection con = DriverManager.getConnection(url, userName, password);

        // Insert - DML
        // prepareStatement - Used for insert with user input and it returns PreparedStatement then insert data with columnNumber, variable
        // executeUpdate - With this method can display show many rows inserted
        PreparedStatement pst = con.prepareStatement(insertQuery);
        pst.setInt(1, id);
        pst.setString(2, name);
        pst.setString(3, dept);
        pst.setDouble(4, fees);
        pst.setString(5, date);

        int rows = pst.executeUpdate();
        System.out.println(rows + " rows affected");
    }

    public static void deleteQuery() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college";
        String userName = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the id to delete: ");
        int id = sc.nextInt();

        String deleteQuery = "delete from studentdata where id = " + id;

        Connection con = DriverManager.getConnection(url, userName, password);

        PreparedStatement pst = con.prepareStatement(deleteQuery);
        int rows = pst.executeUpdate();
        System.out.println(rows + " rows deleted");
    }

    public static void updateQuery() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college";
        String userName = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the id want to update: ");
        int id = sc.nextInt();

        String updateQuery = "update studentdata set dept = 'CSE' where id = " + id;
        Connection con = DriverManager.getConnection(url, userName, password);

        PreparedStatement pst = con.prepareStatement(updateQuery);
        int rows = pst.executeUpdate();
        System.out.println(rows + " rows updated");
    }
}
