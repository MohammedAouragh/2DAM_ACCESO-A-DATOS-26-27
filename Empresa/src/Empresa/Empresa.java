package Empresa;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import com.mysql.jdbc.*;

public class Empresa {

	private static String url = "jdbc:mysql://192.168.222.133:3306/dep_db" ;
	private static String user = "admin";
	private static String password = "12345";
	
	public static void main(String[] args) {
		
		System.out.println("========== 1-Mostrar el contenido de la tabla departamentos =========");
		mostrarDep();
				
		
		System.out.println("========== 2-Mostrar los campos de los empleados del departamento 10 =========");
	

		System.out.println("========== 3-Mostrar los campos del empleado con el máximo salario =========");
			
	}

	public static void mostrarDep() {
		String sql = "Select* from departamentos "; 
		
		 
		 Connection con = null ;
		 Statement st = null ;
		 ResultSet rs = null ;
		 
		 Departamento dep = new Departamento() ;
		 
		 try {
		    con = (Connection) DriverManager.getConnection(url, user , password) ;
		    st = con.createStatement();
		    rs = st.executeQuery(sql);
		
		if(st.execute(sql)) {
			rs = st.getResultSet();
		}
		
		if(rs.next() == true) {
			dep.setNumDep(rs.getInt("dept_no"));
			dep.setNombreDep(rs.getString("dnombre"));
			dep.setLoc(rs.getString("loc"));	
		}
		    
		    
		 }catch (SQLException ex) {
			 System.out.println("SQLException" + ex.getMessage());
			 System.out.println("SQLState" + ex.getSQLState());
			 System.out.println("ERROR" + ex.getErrorCode());
		}
	}
}
