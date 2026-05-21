$(document).ready(function() {
    // Limpar campos
    $('#limpar').on("click", function() {
        $('#dtnascimento, #nome').val('');
    });

    // Redirecionar para pesquisa
    $('#pesquisar').on("click", function() {
        var nome = $('#nome').val();
        var data = $('#dtnascimento').val();
        
        window.location.href = "clientelista.html?nome=" + nome + "&datanascimento=" + data;
    });
});




