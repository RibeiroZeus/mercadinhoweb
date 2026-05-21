/*$(document).ready(function() {
    $('#pesquisar').on("click", function() {
        var end = $('#endereco').val();
        window.location.href = "enderecolista.html?endereco=" + end;
    });
    $('#limpar').on("click", function() { $('#endereco, #numero').val(''); });
});*/
$(document).ready(function() {
    $('#pesquisar').on("click", function() {
        var end = $('#endereco').val();
        var num = $('#numero').val(); // Pega o número do campo
        
        // Envia ambos para a lista
        window.location.href = "enderecolista.html?endereco=" + end + "&numero=" + num;
    });
    
    $('#limpar').on("click", function() { 
        $('#endereco, #numero').val(''); 
    });
});

