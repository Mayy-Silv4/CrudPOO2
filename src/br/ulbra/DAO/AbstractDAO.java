/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.ulbra.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author morce
 */
public abstract class AbstractDAO {

    private static final String DRIVER = "com.mysql.jdbc.Driver";//Driver jdbc 
    private static final String URL = "Jdbc:mysql://local host: 3306/bdaulabanco"; //url do Bd
    private static final String USER = "root"; //login banco
    private static final String PASS = " "; //senha do banco
    
    public static Connection getConnection() throws SQLException{
        try{
          Class.forName(DRIVER);
          return DriverManager.getConnection(URL,USER,PASS); 
        } catch (ClassNotFoundException | SQLException ex){
            JOptionPane.showMessageDialog(null,"Erro: "+ ex.getMessage());
            return null;
        }
        
    }   
    public static void closeConnection(Connection con) {
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(AbstractDAO.class.getName()).log(
                    Level.SEVERE, null, ex);
        }
    }

    public static void closeConnection(Connection con, PreparedStatement stmt) {
        closeConnection(con);
        try {
            if (stmt != null) {
                stmt.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(AbstractDAO.class.getName()).log(
                    Level.SEVERE, null, ex);
        }
    }

    public static void closeConnection(Connection con, PreparedStatement stmt,
            ResultSet rs) {

        closeConnection(con, stmt);

        try {

            if (rs != null) {
                rs.close();
            }

        } catch (SQLException ex) {
            Logger.getLogger(AbstractDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
