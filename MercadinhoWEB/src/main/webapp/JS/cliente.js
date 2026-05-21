
$(document).ready(function() {
    $('#retornar').on("click", function() {
       window.location.href="index.html";
    });
    
    $('#limpar').on("click", function () {
       $('#dtnascimento').val('');
       $('#nome').val('');
    });
    
    $('#salvar').on("click", function() {
        salvar();
    });
});

function salvar() 
{
   $.ajax({
      method: 'POST',
      url: 'ClienteServico?funcao=salvar',
      data : {
          "nome" : $('#nome').val() ,
          "datanascimento": $('#dtnascimento').val() 
      },
      success: function(retorno) {
          Swal.fire({
            title: "Gravação!",
            text: "Cadastro salvo com sucesso!",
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


