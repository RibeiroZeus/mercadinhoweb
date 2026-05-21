
package com.mycompany.mercadinho.entity;


public class Cliente {    
    private int idCliente;
    private String nome;
    private String cpf;
    private String DtaNascimento;

    /**
     * @return the idCliente
     */
    public int getIdCliente() {
        return idCliente;
    }

    /**
     * @param idCliente the idCliente to set
     */
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    /**
     * @return the nome
     */
    public String getNome() {
        return nome;
    }

    /**
     * @param nome the nome to set
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * @return the cpf
     */
    public String getCpf() {
        return cpf;
    }

    /**
     * @param cpf the cpf to set
     */
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    /**
     * @return the DtaNascimento
     */
    public String getDtaNascimento() {
        return DtaNascimento;
    }

    /**
     * @param DtaNascimento the DtaNascimento to set
     */
    public void setDtaNascimento(String DtaNascimento) {
        this.DtaNascimento = DtaNascimento;
    }
    
    
}
