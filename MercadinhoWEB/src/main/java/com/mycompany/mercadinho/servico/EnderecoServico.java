package com.mycompany.mercadinho.servico;

import com.google.gson.Gson;
import com.mycompany.mercadinho.entity.Endereco;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "EnderecoServico", urlPatterns = {"/EnderecoServico"})
public class EnderecoServico extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String funcao = request.getParameter("funcao");
        EnderecoRN rn = new EnderecoRN();
        
        switch (funcao) {
            case "salvar": {
                Endereco end = new Endereco();
                end.setEndereco(request.getParameter("endereco"));
                end.setNumero(request.getParameter("numero"));
                end.setComplemento(request.getParameter("complemento"));
                end.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
                end.setIdCidade(Integer.parseInt(request.getParameter("idCidade")));
                rn.Incluir(end);
                break;
            }
            case "alterar": {
                Endereco end = new Endereco();
                end.setIdEndereco(Integer.parseInt(request.getParameter("idEndereco")));
                end.setEndereco(request.getParameter("endereco"));
                end.setNumero(request.getParameter("numero"));
                rn.Alterar(end);
                break;
            }            
            case "deletar": {
                Endereco end = new Endereco();
                end.setIdEndereco(Integer.parseInt(request.getParameter("idEndereco")));
                rn.Excluir(end);
                break;
            }
            case "selecionar": {
    try {
        Endereco filtro = new Endereco();
        String idParam = request.getParameter("idEndereco");
        String endParam = request.getParameter("endereco");
        String numParam = request.getParameter("numero"); // Captura o número
        
        if (idParam != null && !idParam.isEmpty()) filtro.setIdEndereco(Integer.parseInt(idParam));
        if (endParam != null && !endParam.isEmpty()) filtro.setEndereco(endParam);
        if (numParam != null && !numParam.isEmpty()) filtro.setNumero(numParam); // Seta no filtro
        
        ArrayList<Endereco> lista = rn.Consultar(filtro);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().println(new Gson().toJson(lista));
    } catch (SQLException ex) { 
        response.sendError(500, ex.getMessage()); 
    }
    break;
}

           /* case "selecionar": {
                try {
                    Endereco filtro = new Endereco();
                    String idParam = request.getParameter("idEndereco");
                    String endParam = request.getParameter("endereco");
                    
                    if (idParam != null && !idParam.isEmpty()) filtro.setIdEndereco(Integer.parseInt(idParam));
                    if (endParam != null && !endParam.isEmpty()) filtro.setEndereco(endParam);
                    
                    ArrayList<Endereco> lista = rn.Consultar(filtro);
                    response.setContentType("application/json;charset=UTF-8");
                    response.getWriter().println(new Gson().toJson(lista));
                } catch (SQLException ex) { response.sendError(500, ex.getMessage()); }
                break;
            }*/
        }      
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException { processRequest(req, resp); }
}
