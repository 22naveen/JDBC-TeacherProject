package teacherOperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TeacherDAO {
	static Connection con=null;

static {
	try {
		Class.forName("org.postgresql.Driver");
		con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/your-database?user=user-name&password=your-password");
	
	} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

	public static void saveTeacher(Teacher t1) {
		String query="insert into teacher values(?,?,?)";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setInt(1, t1.getId());
			pstmt.setString(2, t1.getName());
			pstmt.setString(3, t1.getSubject());
			pstmt.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static Teacher getTeacherObject(int id) {
		Teacher t1=null;
		String query="select * from teacher where id=?";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setInt(1, id);
			ResultSet rs=pstmt.executeQuery();
			rs.next();
			int tid=rs.getInt(1);
			String tname=rs.getString(2);
			String tsubject=rs.getString(3);
			
			t1=new Teacher(tid,tname,tsubject);
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	   return t1;
	}

	public static void updateTeacher(int id, String name, String subject) {
		String query="update teacher set name=?,subject=? where id=?";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setString(1, name);
			pstmt.setString(2, subject);
			pstmt.setInt(3, id);
			pstmt.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	public static void deleteTeacher(int id) {
		String query="delete from teacher where id=?";
		try {
			PreparedStatement pstmt=con.prepareStatement(query);
			pstmt.setInt(1, id);
			pstmt.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	

}
