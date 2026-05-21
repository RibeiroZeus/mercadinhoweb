$(document).ready(function() {
    carregarDados();
    $('#retornar').on("click", function() { window.location.href="enderecolista.html"; });
    $('#salvar').on("click", function() { salvarAlteracao(); });
});

function carregarDados() {
    const id = new URLSearchParams(window.location.search).get('id');
    if (id) {
        $.ajax({
            method: 'GET',
            url: 'EnderecoServico?funcao=selecionar&idEndereco=' + id,
            dataType: 'json',
            success: function(retorno) {
                if(retorno.length > 0) {
                    const d = retorno[0];
                    $('#idEndereco').val(d.idEndereco);
                    $('#endereco').val(d.Endereco);
                    $('#numero').val(d.Numero);
                }
            }
        });
    }
}
function salvarAlteracao() {
    $.ajax({
        method: 'POST',
        url: 'EnderecoServico?funcao=alterar',
        data : {
            "idEndereco" : $('#idEndereco').val(),
            "endereco" : $('#endereco').val(),
            "numero": $('#numero').val()
        },
        success: function() {
           
            Swal.fire({
                title: "Editado!",
                text: "Endereço atualizado com sucesso!",
                icon: "success",
                confirmButtonText: "OK"
            }).then((result) => {
                if (result.isConfirmed) {
                    window.location.href="enderecolista.html";
                }
            });
        },
        error: function() {
            Swal.fire("Erro!", "Não foi possível atualizar o endereço.", "error");
        }
    }); 
}
/*function salvarAlteracao() {
    $.ajax({
        method: 'POST',
        url: 'EnderecoServico?funcao=alterar',
        data : {
            "idEndereco" : $('#idEndereco').val(),
            "endereco" : $('#endereco').val(),
            "numero": $('#numero').val()
        },
        success: function() {
            Swal.fire("Sucesso!", "Endereço atualizado!", "success")
            .then(() => { window.location.href="enderecolista.html"; });
        }
    }); 
}
*/