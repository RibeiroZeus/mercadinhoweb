$(document).ready(function() {
    carregarPagina();
    $('#novo').on("click", function() { window.location.href="endereco.html"; });
    $('#pesquisar').on("click", function() { window.location.href="enderecopesquisar.html"; });
    $('#retornar').on("click", function() { window.location.href="index.html"; });
});

function carregarPagina() {
    const params = new URLSearchParams(window.location.search);
    const busca = params.get('endereco') || "";

    $.ajax({
        method: 'GET',
        url: 'EnderecoServico?funcao=selecionar&endereco=' + busca,
        dataType: 'json',
        success: function(retorno) {
            $('#dados_endereco').empty();
            $.each(retorno, function(i, item) {
                $('#dados_endereco').append(`
                    <tr>
                        <td>${item.Endereco}</td>
                        <td>${item.Numero}</td>
                        <td>${item.idCliente}</td>
                        <td>
                            <button class="btn btn-danger btn-sm" onclick="deletar(${item.idEndereco})">Excluir</button>
                            <button class="btn btn-warning btn-sm" onclick="editar(${item.idEndereco})">Editar</button>
                        </td>
                    </tr>`);
            });
        }
    });
}

function deletar(id) {
    Swal.fire({ title: 'Excluir?', icon: 'warning', showCancelButton: true }).then((result) => {
        if (result.isConfirmed) {
            $.ajax({
                method: 'POST',
                url: 'EnderecoServico?funcao=deletar',
                data: { "idEndereco": id },
                success: function() { carregarPagina(); }
            });
        }
    });
}

function editar(id) { window.location.href = "enderecoeditar.html?id=" + id; }
