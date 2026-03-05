package JDBCLearning;

import java.sql.*;

public class Commit {
    public static void main(String[] args) throws Exception {
//        commit();
        commitandrollback();
    }
    public static void commit() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college";
        String userName = "root";
        String password = "root";

        String query1 = "update studentdata set fees = 22000.990 where name = 'ajay'";
        String query2 = "updat studentdata set fees = 22000.590 where name = 'abi'";
        Connection con = DriverManager.getConnection(url, userName, password);

        PreparedStatement st1 = con.prepareStatement(query1);
        con.setAutoCommit(false);
        int row1 = st1.executeUpdate();
        System.out.println(row1 + " rows updated");

        PreparedStatement st2 = con.prepareStatement(query2);
        int row2 = st2.executeUpdate(query2);
        System.out.println(row2 + " rows updated");

        if (row1 > 0 && row2 > 0) {
            con.commit();
        }
        con.close();
    }

    public static void commitandrollback() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college";
        String userName = "root";
        String password = "root";
        String query1 = "update studentdata set fees = 40000 where id = 1";
        String query2 = "update studentdata set fees = 40000 where id = 5";
        String query3 = "update studentdata set fees = 40000 where id = 3";
        String query4 = "update studentdata set fees = 40000 where id = 4";

        Connection con = DriverManager.getConnection(url, userName, password);
        con.setAutoCommit(false);

        Statement st = con.createStatement();
        st.addBatch(query1);
        st.addBatch(query2);
        st.addBatch(query3);
        st.addBatch(query4);

        int[] arr = st.executeBatch();
        int count = 0;
        for(int i : arr) {
            count++;
            if(i>0) {
                continue;
            } else {
                con.rollback();
            }
        }
        System.out.println(count + " rows affected");
        con.commit();
        con.close();
    }
}
