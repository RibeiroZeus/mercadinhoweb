$(document).ready(function() {
    $('#retornar').on("click", function() {
       window.location.href="index.html";
    });
    
    $('#pesquisar').on("click", function() {
       window.location.href="clientepesquisar.html";
    });
    
    $('#novo').on("click", function() {
       window.location.href="cliente.html";
    });
           
});

$(function (){
  carregarPagina();  
});

function carregarPagina()
{
    var usuario = "";
    var datanascimento = "";
    
    try {
      var params = new URLSearchParams(window.location.search);
      usuario = params.get('nome');
      datanascimento = params.get('datanascimento');
    } 
    catch (e) {
       console.log("pesuisa sem parâmetros");
    }   
     
    $.ajax({
      method: 'GET',
      url: 'ClienteServico?funcao=selecionar&nome=' + usuario + '&dtnascimento=' + datanascimento,
      dataType: 'json',
      beforeSend: function() {
            $('#dados_usuario').empty();
            $('#dados_usuario').append("<tr><td colspan='3'><center>Carregando Dados ....</center></td></tr>");
      },
      success: function(retorno) {
          
        $('#dados_usuario').empty();
        $.each(retorno, function(index, chave){
             $('#dados_usuario').append(
                " <tr> " +
                "   <td> " +  chave.nome + " </td> " +
                "   <td> " + chave.DtaNascimento + "</td>" +
                " <td> " +
                "    <button type='button' class='btn btn-success' onClick='deletar("+ chave.idCliente + ");'>Excluir</button>" +
                "    <button type='button' class='btn btn-success' onClick='editar("+ chave.idCliente + ");' >Editar</button>" +
                "  </td>" +
                "</tr>");
        });

     }
   }); 
}

function editar(id)
{
     window.location.href="clienteeditar.html?id=" + id;
}

function deletar(id) {
     $.ajax({
      method: 'POST',
      url: 'ClienteServico?funcao=deletar',
      data : {
         "idcliente" : id 
      },
      success: function(retorno) {
          Swal.fire({
            title: "Deleção!",
            text: "Cliente deletado com sucesso!",
            icon: "success"
          }).then((result) => {
                if (result.isConfirmed) 
                {
                   window.location.href="clientelista.html";
                    
                }
            });
      

      }
   });
}


