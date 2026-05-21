
package com.mycompany.mercadinho.servico;

import com.mycompany.mercadinho.conexao.Conexao;
import com.mycompany.mercadinho.entity.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteRN {
    
    public boolean Incluir(Cliente cli)
    {
        String sql = "insert into Cliente( Nome, CPF, DtNascimento)"
                    + " values ("
                    + "'" +  cli.getNome() + "','" + cli.getCpf() + "','"
                    + cli.getDtaNascimento() +"');";
        
        Conexao com = new Conexao();
        
        return com.Executar(sql);
    
    }
    
    public boolean Excluir(Cliente cli)
    {
        String sql = "Delete from Cliente where " +
                     " idCliente='" +  String.valueOf(cli.getIdCliente())+ "'";
                       
        Conexao com = new Conexao();
        
        return com.Executar(sql);
    }
    
    public boolean Alterar(Cliente cli)
    {       
        String sql = " update Cliente set " +
                     " Nome = '" + cli.getNome() + "'," +
                     " DtNascimento= '" +cli.getDtaNascimento() + "'" +
                     " where " + 
                     " idCliente='" +  String.valueOf(cli.getIdCliente())+ "'";
                       
        Conexao com = new Conexao();
        
        return com.Executar(sql);
    }        
    
    public ArrayList<Cliente> Consultar(Cliente cli) 
            throws SQLException
    {
        ArrayList<Cliente> ListaClientes = new ArrayList<>();
        
        String sql = "Select * from Cliente Where 1=1";
        
        if ( cli != null)
        {
            if (cli.getIdCliente()>0)
            {
               sql += " and idCliente =" + cli.getIdCliente();
            }
            
            if ( cli.getNome() != null)
            {
                if (!cli.getNome().isEmpty())
                sql += " and Nome = '" + cli.getNome() + "'";
            }
           
            if (cli.getDtaNascimento() != null)
            {
                if (!cli.getDtaNascimento().isEmpty())
                sql += " and DtNascimento = '" + cli.getDtaNascimento()+ "'";
            }
        
        }
        
        Conexao com = new Conexao();
        ResultSet rs= com.ExecutarQuery(sql);
        
        while (rs.next())
        {
            try {
                         
                Cliente clinovo = new Cliente();
                clinovo.setCpf(rs.getString("CPF"));
                clinovo.setIdCliente(rs.getInt("idCliente"));
                clinovo.setNome(rs.getString("Nome"));
                clinovo.setDtaNascimento(rs.getString("DtNascimento"));
                
                
                ListaClientes.add(clinovo);
            } 
            catch (SQLException ex) {
                System.getLogger(ClienteRN.class.getName())
                        .log(System.Logger.Level.ERROR, (String) null, ex);
            }
            
        }
        
        
        return ListaClientes;
    }
    
    
    
}
