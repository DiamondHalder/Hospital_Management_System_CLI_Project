import java.sql.*;

public class Main {
    public static void main(String[] args) {
        //create(7,123445);
		//create(18,"xyz","male",18,kuril);
		create("kuril","Bangladesh");
		//create(100,"xyz","adhaskj");
		
         //getAll();
         //getUser(33);
        //update("barishal", 34);//provider
		//update(100,11);//patient
		//update("japan","tokyo");//address
		//update(7628371,10);
       //delete(100);
    }
/*/////////////////////////////////////////////////////////////////////////////////////////////////	
	//for patient
private static void create(int p_id, String p_name, String p_gender,int p_age,String city ) 
    {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("insert into patient (p_id,p_name,p_gender,p_age,city) values (?, ?, ?, ?, ?)");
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
	

	
	


//for patient
     private static void getAll() 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from patient");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3)+"  "+ rs.getInt(1)+" "+rs.getString(5));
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
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("select p_id, p_name, p_gender,p_age,city from patient where p_id = ?");
            stmt.setInt(1, p_id);
            ResultSet rs = stmt.executeQuery();
			System.out.println("Found!!!!!!!!!!!!!!!!");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3)+"  "+ rs.getInt(4)+" "+rs.getString(5));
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
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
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
	
	
	

	
	

	
//for patient
	 private static void delete(int p_id)
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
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
    }*/
/////////////////////////////////////////////////////////////////////////////////////////////////////////////
//city country
   private static void create(String city, String country) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("insert into p_address (city,country) values (?, ?)");
            stmt.setString(1, city);
            stmt.setString(2, country);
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

    private static void getAll() 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from p_address");
            while (rs.next())
                System.out.println(rs.getString(1) + "  " + rs.getString(2));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void getUser(String city) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("select city,country from p_address where city = ?");
            stmt.setString(1, city);
            ResultSet rs = stmt.executeQuery();
			System.out.println("Found!!!!!!!!!!!!!!!!");
            while (rs.next())
                System.out.println(rs.getString(1) + "  " + rs.getString(2));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void update(String country, String city) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "country");
            PreparedStatement stmt = con.prepareStatement("update p_address set country = ? where city = ?");
            stmt.setString(1, country);
            stmt.setString(2, city);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Update Successful!!!");
                getUser(city);
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void delete(String city) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("delete from p_address where city = ?");
            stmt.setString(1, city);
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
/////////////////////////////////////////////////////////////////////////////////////////////////////////////	
/*//for d-phone
    private static void create(int d_id, int d_phone) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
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
	// for d-phone
    private static void getAll() 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from d_phone");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getInt(2));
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
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("select d_id,d_phone from d_phone  where d_id = ?");
            stmt.setInt(1,d_id);
            ResultSet rs = stmt.executeQuery();
			System.out.println("Found!!!!!!!!!!!!!!!!");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getInt(2));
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
                    "jdbc:oracle:thin:@localhost:1521:xe", "r", "diamond");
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
	
//for d-phone
    private static void delete(int d_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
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
/////////////////////////////////////////////////////////////////////////////////////////////////////////	
	
//for p_phone	
	 private static void create(int p_id,int p_phone) 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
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
//for p_phone	
	 private static void getAll() 
	 {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from p_phone");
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
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("select p_id,p_phone from p_phone where p_id = ?");
            stmt.setInt(1, p_id);
            ResultSet rs = stmt.executeQuery();
			System.out.println("Found!!!!!!!!!!!!!!!!");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getInt(2));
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
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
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
//for p_phone
	 private static void delete(int p_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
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
	


//////////////////////////////////////////////////////////////////////////////////////////////////////
//provider table	
	
	
	
	 private static void create(int pro_id, String pro_name,String pro_address) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("insert into provider (pro_id,pro_name,pro_address) values (?, ?, ?)");
            stmt.setInt(1, pro_id);
            stmt.setString(2, pro_name);
		    stmt.setString(3, pro_address);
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

    private static void getAll() 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("select * from provider");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void getUser(int pro_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("select pro_id,pro_name,pro_address from provider where pro_id = ?");
            stmt.setInt(1, pro_id);
            ResultSet rs = stmt.executeQuery();
			System.out.println("Found!!!!!!!!!!!!!!!!");
            while (rs.next())
                System.out.println(rs.getInt(1) + "  " + rs.getString(2) + "  " + rs.getString(3));
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void update(String pro_address,int pro_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("update provider set pro_address = ? where pro_id = ?");
            stmt.setString(1, pro_address);
            stmt.setInt(2, pro_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Update Successful!!!");
                getUser(pro_id);
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void delete(int pro_id) 
	{
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "rifat", "diamond");
            PreparedStatement stmt = con.prepareStatement("delete from provider where pro_id = ?");
            stmt.setInt(1, pro_id);
            stmt.execute();
            if (stmt.getUpdateCount() == 1) {
                System.out.println("Delete Successful!!!");
                getAll();
            }
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }*/	
	
	
	
}  