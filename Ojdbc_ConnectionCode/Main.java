import java.sql.*;

public class Main {
    public static void Main(String[] args) {
        //create(7,5116545615);
        getAll();
        // getUser(1);
       // update("550", 1);
       // delete(3);
    }
//for d-phone
    private static void create(int d_id, int d_phone) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("insert into d_phone (d_id,d_phone) values (?, ?)");
            stmt.setInt(1,d_id);
            stmt.setInt(2,d_phone);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Create Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
//for p_phone	
	 private static void create(int p_id,int p_phone) 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("insert into users (p_id,p_phone) values (?, ?)");
            stmt.setInt(1, p_id);
            stmt.setInt(2, p_phone);
            
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Create Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
	
	
//for patient
private static void create(int p_id, String p_name, String p_gender,int p_age,String city ) 
    {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("insert into patient (p_id,p_name,p_gender,p_age,city) values (?, ?, ?, ?,?)");
            stmt.setInt(1, p_id);
            stmt.setString(2, p_name);
            stmt.setString(3, p_gender);
			stmt.setInt(4, p_age);
            stmt.setString(5, city);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Create Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
// for d-phone
    private static void getAll() 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from d_phone");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getInt(2));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
//for p_phone	
	 private static void getAll() 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from p_phone");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getInt(2));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

//for patient
     private static void getAll() 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from patient");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3)+"  "+ rs.getInt(1)+" "+rs.getString(5));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

	
//for d-phone
    private static void getUser(int d_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("select d_id,d_phone from d_phone  where d_id = ?");
            stmt.setInt(1,d_id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getInt(2));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }


	
//for p_phone
	
	 private static void getUser(int p_id) 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("select p_id,p_phone from p_phone where p_id = ?");
            stmt.setInt(1, p_id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getInt(2));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
//for patient

	 private static void getUser(int p_id) 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("select p_id, p_name, p_gender,p_age,city from patient where p_id = ?");
            stmt.setInt(1, p_id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3)+"  "+ rs.getInt(1)+" "+rs.getString(5));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
	
//for d-phone
    private static void update( int d_phone, int d_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("update d_phone set d_phone = ? where d_id = ?");
            stmt.setInt(1, d_phone);
            stmt.setInt(2, d_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Update Successful!!!");
                getUser(d_id);
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
	
	//for p_phone
	
	 private static void update(int p_phone, int p_id) 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("update p_phone set p_phone = ? where p_id = ?");
            stmt.setInt(1, p_phone);
            stmt.setInt(2, p_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Update Successful!!!");
                getUser(p_id);
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
//for patient

	private static void update(int p_age, int p_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("update patient set p_age = ? where p_id = ?");
            stmt.setInt(1, p_age);
            stmt.setInt(2, p_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Update Successful!!!");
                getUser(p_id);
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
	
//for d-phone
    private static void delete(int d_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("delete from d_phone where d_id = ?");
            stmt.setInt(1, d_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Delete Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
//for p_phone
	 private static void delete(int p_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("delete from p_phone where p_id = ?");
            stmt.setInt(1, p_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Delete Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
//for patient
	 private static void delete(int p_id)
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "scott", "tiger");
            PreparedStatement stmt = con.prepareStatement("delete from patient where p_id = ?");
            stmt.setInt(1, p_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Delete Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
	
	
	
}  