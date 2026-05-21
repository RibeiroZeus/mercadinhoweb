
package com.mycompany.mercadinho.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Conexao {
    
    private String local = "bancoaula2.mysql.dbaas.com.br";
    private String database = "bancoaula2";
    private String usuario = "bancoaula2";
    private String senha = "Protasio@2025";
    
    private Connection Conectar() 
         throws ClassNotFoundException, SQLException
    {
       Connection con;
       String driveName = "com.mysql.cj.jdbc.Driver";
       Class.forName(driveName);
       
       String StringConexao = "jdbc:mysql://" + local + "/" 
               + database + "?useTimezone=true&serverTimezone=UTC&useSSL=false";
      
       con = DriverManager.getConnection(StringConexao, usuario,senha);
       return con;
    }
    
    public ResultSet ExecutarQuery(String sql)
    {
        ResultSet rs = null; 
        try {
            Connection con;
            con = Conectar();
            PreparedStatement stm = con.prepareStatement(sql);
            rs = stm.executeQuery();
        } 
        catch (ClassNotFoundException | SQLException ex) {
            System.getLogger(Conexao.class.getName())
                    .log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return rs;
    
    }
    
    public boolean Executar(String sql)
    {
        try {
            Connection con;
            con = Conectar();
            PreparedStatement stm = con.prepareStatement(sql);
            stm.execute();
            return true;
            
        } catch (ClassNotFoundException | SQLException ex) {
            System.getLogger(Conexao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    
}
