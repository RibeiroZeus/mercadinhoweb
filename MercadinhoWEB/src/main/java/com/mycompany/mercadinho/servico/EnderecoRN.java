/*package com.mycompany.mercadinho.servico;

import com.mycompany.mercadinho.conexao.Conexao;
import com.mycompany.mercadinho.entity.Endereco;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EnderecoRN {

    public boolean Incluir(Endereco end) {
        String sql = "insert into Endereco(Endereco, Numero, Complemento, idCliente, idCidade) values ("
                + "'" + end.getEndereco() + "','" + end.getNumero() + "','"
                + end.getComplemento() + "'," + end.getIdCliente() + "," + end.getIdCidade() + ");";
        return new Conexao().Executar(sql);
    }

    public boolean Excluir(Endereco end) {
        String sql = "Delete from Endereco where idEndereco=" + end.getIdEndereco();
        return new Conexao().Executar(sql);
    }

    public boolean Alterar(Endereco end) {
        String sql = "update Endereco set Endereco='" + end.getEndereco() + "', Numero='" + end.getNumero() + "' "
                + "where idEndereco=" + end.getIdEndereco();
        return new Conexao().Executar(sql);
    }

    public ArrayList<Endereco> Consultar(Endereco end) throws SQLException {
        ArrayList<Endereco> lista = new ArrayList<>();
        String sql = "Select * from Endereco Where 1=1";

        if (end != null) {
            if (end.getIdEndereco() > 0) sql += " and idEndereco =" + end.getIdEndereco();
            if (end.getEndereco() != null && !end.getEndereco().isEmpty()) 
                sql += " and Endereco LIKE '%" + end.getEndereco() + "%'";
        }

        ResultSet rs = new Conexao().ExecutarQuery(sql);
        while (rs.next()) {
            Endereco e = new Endereco();
            e.setIdEndereco(rs.getInt("idEndereco"));
            e.setEndereco(rs.getString("Endereco"));
            e.setNumero(rs.getString("Numero"));
            e.setComplemento(rs.getString("Complemento"));
            e.setIdCliente(rs.getInt("idCliente"));
            e.setIdCidade(rs.getInt("idCidade"));
            lista.add(e);
        }
        return lista;
    }
}
*/
package com.mycompany.mercadinho.servico;

import com.mycompany.mercadinho.conexao.Conexao;
import com.mycompany.mercadinho.entity.Endereco;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EnderecoRN {

    public boolean Incluir(Endereco end) {
        String sql = "insert into Endereco(Endereco, Numero, Complemento, idCliente, idCidade) values ("
                + "'" + end.getEndereco() + "','" + end.getNumero() + "','"
                + end.getComplemento() + "'," + end.getIdCliente() + "," + end.getIdCidade() + ");";
        return new Conexao().Executar(sql);
    }

    public boolean Excluir(Endereco end) {
        String sql = "Delete from Endereco where idEndereco=" + end.getIdEndereco();
        return new Conexao().Executar(sql);
    }

    public boolean Alterar(Endereco end) {
        String sql = "update Endereco set Endereco='" + end.getEndereco() + "', Numero='" + end.getNumero() + "' "
                + "where idEndereco=" + end.getIdEndereco();
        return new Conexao().Executar(sql);
    }

    public ArrayList<Endereco> Consultar(Endereco end) throws SQLException {
        ArrayList<Endereco> lista = new ArrayList<>();
        String sql = "Select * from Endereco Where 1=1";

        if (end != null) {
            if (end.getIdEndereco() > 0) sql += " and idEndereco =" + end.getIdEndereco();
            
            if (end.getEndereco() != null && !end.getEndereco().isEmpty()) 
                sql += " and Endereco LIKE '%" + end.getEndereco() + "%'";
            
            // FILTRO POR NÚMERO ADICIONADO AQUI
            if (end.getNumero() != null && !end.getNumero().isEmpty())
                sql += " and Numero = '" + end.getNumero() + "'";
        }

        ResultSet rs = new Conexao().ExecutarQuery(sql);
        while (rs.next()) {
            Endereco e = new Endereco();
            e.setIdEndereco(rs.getInt("idEndereco"));
            e.setEndereco(rs.getString("Endereco"));
            e.setNumero(rs.getString("Numero"));
            e.setComplemento(rs.getString("Complemento"));
            e.setIdCliente(rs.getInt("idCliente"));
            e.setIdCidade(rs.getInt("idCidade"));
            lista.add(e);
        }
        return lista;
    }
}
