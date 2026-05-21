
package com.mycompany.mercadinho.servico;

import com.google.gson.Gson;
import com.mycompany.mercadinho.entity.Cliente;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "ClienteServico", urlPatterns = {"/ClienteServico"})
public class ClienteServico extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String funcao = request.getParameter("funcao");
        
        switch (funcao) {
            case "alterar" : {
                Cliente cli = new Cliente();
                ClienteRN clienteRn = new ClienteRN();
                cli.setDtaNascimento(request.getParameter("datanascimento"));
                cli.setNome(request.getParameter("nome"));
                cli.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
               
                clienteRn.Alterar(cli);
               
                break;
            }            
            case "deletar" : {
                ClienteRN clienteRN = new ClienteRN();
                Cliente cli = new Cliente();
                cli.setIdCliente(Integer.parseInt(request.getParameter("idcliente")));
                clienteRN.Excluir(cli);
                break;
            }
            case "salvar" :
            {
                Cliente cli = new Cliente();
                ClienteRN clienteRn = new ClienteRN();
                cli.setDtaNascimento(request.getParameter("datanascimento"));
                cli.setNome(request.getParameter("nome"));
                
                boolean Incluir = clienteRn.Incluir(cli);
                
                break;
            }    
            case "selecionar":
            {
                try {
                    ClienteRN cli = new ClienteRN();
                    Cliente cliente = new Cliente();
                    try {
                        cliente.setIdCliente(Integer.parseInt(request.getParameter("idCliente")));
                    }
                    catch(Exception e)
                    {
                        cliente.setIdCliente(0);
                    }
                    
                    try {
                        if (!request.getParameter("nome").equals("null"))
                        cliente.setNome(request.getParameter("nome"));
                    }
                    catch(Exception e)
                    {
                        cliente.setNome("");    
                    }
                    try {
                      if (!request.getParameter("dtnascimento").equals("null"))
                        cliente.setDtaNascimento(request.getParameter("dtnascimento"));
                    }
                    catch(Exception e)
                    {
                      cliente.setDtaNascimento("");      
                    }
                    ArrayList<Cliente> ListaClientes = cli.Consultar(cliente);
                    Gson gs = new Gson();
                    response.setContentType("text/html;charset=UTF-8");
                    PrintWriter out = response.getWriter();
                    out.println(gs.toJson(ListaClientes));
                                       
                    break;
                } catch (SQLException ex) {
                    System.getLogger(ClienteServico.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }

            default:
                throw new AssertionError();
        }      
        
        
        
        
        
        
     
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
