package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.TinyDTO;

public class TinyDAO {
	
	private Connection getConnection() throws ClassNotFoundException, SQLException {  // DBMS 접속
		Class.forName("oracle.jdbc.driver.OracleDriver");
	    Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
		return conn;
	}
	
	public List<TinyDTO> selectList() {
			List<TinyDTO> list = new ArrayList<TinyDTO>();
			Connection conn = null;
			Statement stmt = null;
			PreparedStatement pstmt = null;
			ResultSet rs = null;
			try {
			    conn = getConnection();
			    pstmt = conn.prepareStatement("SELECT * FROM tiny");
			    rs = pstmt.executeQuery();
			    
			    while (rs.next()) {
			        int num = rs.getInt("num");
			        String content = rs.getString("content");
			        list.add(new TinyDTO(num, content));
			    }
			    
			} catch (SQLException e) {
				System.out.println("데이터베이스 오류: " + e.getMessage());
			} catch (ClassNotFoundException e) {
				System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
			} finally {
			    try {
			        if (rs != null) rs.close();
			        if (stmt != null) stmt.close();
			        if (conn != null) conn.close();
			    } catch (SQLException e) {
			    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
			    }
			}
			return list;
	}

}
