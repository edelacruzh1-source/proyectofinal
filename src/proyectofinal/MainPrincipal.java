
package proyectofinal;
import Conexion.CreateConnection;
import Formularios.*;
import java.sql.SQLException;

//librerias para manipular datos
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;


public class MainPrincipal {

    /**
     * @param args the command line arguments
     * @throws java.sql.SQLException
     */
    public static void main(String[] args) throws SQLException {
        // TODO code application logic here
        
        CreateConnection conexion = new CreateConnection();
        Connection con=conexion.getConnection();
            try{
                Statement smt=con.createStatement();
                String qry="insert into public.cliente(nombre, apellido, limite_credito)"+"values('Pedro','Pedrito',1000.00)";
                int filasInsertadas=smt.executeUpdate(qry);
                System.out.printf("Total de Registros insetados %s\n",filasInsertadas);
                smt.close();
               }
            catch(SQLException e){
                e.getMessage();
                }   
        
    }
    
    
}
