
package cadastroexercicio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;


public class CadastroExercicio {

    public static final Logger LOGGER = Logger.getLogger(CadastroExercicio.class.getName());
    public static final String URL = "jdbc:mysql://localhost:3306/cadastro_db";
    public static final String USER = "root";
    public static final String PASSWORD = ""; 
    
    public static void main(String[] args) {
        // TODO code application logic here
         try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Driver do MySQL não encontrado.", e);
            return; 
        }        
        
        System.out.println("Conectado com sucesso!");
        java.awt.EventQueue.invokeLater(() -> new TelaCadastro().setVisible(true));
               
    }
}
