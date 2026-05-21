package com.mycompany.mercadinho.entity;

public class Endereco {
    private int idEndereco;
    private String Endereco; 
    private String Numero;
    private String Complemento;
    private int idCliente;
    private int idCidade;

    public int getIdEndereco() { return idEndereco; }
    public void setIdEndereco(int idEndereco) { this.idEndereco = idEndereco; }

    public String getEndereco() { return Endereco; }
    public void setEndereco(String Endereco) { this.Endereco = Endereco; }

    public String getNumero() { return Numero; }
    public void setNumero(String Numero) { this.Numero = Numero; }

    public String getComplemento() { return Complemento; }
    public void setComplemento(String Complemento) { this.Complemento = Complemento; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdCidade() { return idCidade; }
    public void setIdCidade(int idCidade) { this.idCidade = idCidade; }
}
