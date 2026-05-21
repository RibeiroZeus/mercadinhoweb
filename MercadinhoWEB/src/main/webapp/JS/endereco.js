$(document).ready(function() {
    $('#retornar').on("click", function() { window.location.href="enderecolista.html"; });
    $('#limpar').on("click", function () { $('input').val(''); });
    $('#salvar').on("click", function() { salvar(); });
});

function salvar() {
    $.ajax({
      method: 'POST',
      url: 'EnderecoServico?funcao=salvar',
      data : {
          "endereco" : $('#endereco').val(),
          "numero": $('#numero').val(),
          "complemento": $('#complemento').val(),
          "idCliente": $('#idCliente').val(),
          "idCidade": $('#idCidade').val()
      },
      success: function() {
          Swal.fire("Sucesso!", "Endereço cadastrado!", "success")
          .then(() => { window.location.href="enderecolista.html"; });
      }
   }); 
}
