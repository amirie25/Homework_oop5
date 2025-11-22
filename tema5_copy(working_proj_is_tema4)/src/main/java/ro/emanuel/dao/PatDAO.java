package ro.emanuel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ro.emanuel.helper.DBHelper;
import ro.emanuel.pojo.Pat;

public class PatDAO {
	
	public static Pat getPatById(int id) throws ClassNotFoundException, SQLException {
	    Connection con = DBHelper.getConnection();
	    
	    String q = "select * from tb1 where id = ?";
	    PreparedStatement ps = con.prepareStatement(q);
	    ps.setInt(1, id);
	    ResultSet rs = ps.executeQuery();
	    
	    if (rs.next()) {
	        return new Pat(rs.getInt("id"), rs.getString("material"), rs.getString("type"));
	    }
	    
	    rs.close();
	    ps.close();
	    
	    return null;
	}
	
	public static void create(Pat pat) throws ClassNotFoundException, SQLException {
		Connection con = DBHelper.getConnection();
		
		String q = "insert into tb1 (material, type) values (?, ?)";
		PreparedStatement ps = con.prepareStatement(q);
		ps.setString(1, pat.getMaterial());
		ps.setString(2, pat.getType());
		ps.executeUpdate();
		
		ps.close();
	}

}
