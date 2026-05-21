$(document).ready(function() {
    $('#retornar').on("click", function() {
       window.location.href="clientelista.html";
    });
    
    $('#limpar').on("click", function () {
       $('#dtnascimento').val('');
       $('#nome').val('');
    });
    
    $('#salvar').on("click", function() {
        salvar();
    });
});

$(function (){
  carregarDados();  
});

function carregarDados()
{
    var idcliente = "";
    
    try {
      var params = new URLSearchParams(window.location.search);
      idcliente = params.get('id');
    } 
    catch (e) {
       console.log("recarregar sem parâmetros");
    }   
     
    $.ajax({
      method: 'GET',
      url: 'ClienteServico?funcao=selecionar&idCliente=' + idcliente ,
      dataType: 'json',
      success: function(retorno) {
        $.each(retorno, function(index, chave){
            $('#id').val(chave.idCliente);
            $('#nome').val(chave.nome);
            $('#dtnascimento').val(chave.DtaNascimento);
            
        });

     }
   });
}

function salvar()
{
    $.ajax({
      method: 'POST',
      url: 'ClienteServico?funcao=alterar',
      data : {
          "nome" : $('#nome').val() ,
          "datanascimento": $('#dtnascimento').val(),
          "idCliente" : $('#id').val()
      },
      success: function(retorno) {
          Swal.fire({
            title: "Gravação!",
            text: "Cliente editado com sucesso!",
            icon: "success"
          }).then((result) => {
                if (result.isConfirmed) 
                {
                   window.location.href="clientelista.html";
                   console.log(retorno);  
                }
            });
      

      }
   }); 
}

