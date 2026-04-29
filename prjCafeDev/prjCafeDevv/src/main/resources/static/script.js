document.addEventListener("DOMContentLoaded", () => {

    document.getElementById("clienteForm")
        .addEventListener("submit", cadastrarCliente);

    document.getElementById("pedidoForm")
        .addEventListener("submit", cadastrarPedido);

});

const API = "http://localhost:8080";


function cadastrarCliente(e) {
    e.preventDefault();

    const nome = document.getElementById("nome").value;
    const email = document.getElementById("email").value;

    fetch(`${API}/clientes`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ nome, email })
    })
    .then(() => alert("Cliente cadastrado!"))
    .catch(err => console.error(err));
}

function buscarCliente() {

    const id = document.getElementById("clienteId").value;

    fetch(`${API}/clientes/${id}`)
    .then(res => {
        if (!res.ok) throw new Error("Cliente não encontrado");
        return res.json();
    })
    .then(data => {
        document.getElementById("resultadoCliente").innerHTML = `
            <h3>ID: ${data.id}</h3>
            Nome: ${data.nome} <br>
            Email: ${data.email}
        `;
    })
    .catch(() => {
        document.getElementById("resultadoCliente").innerHTML = "Cliente não encontrado";
    });
}

function excluirCliente() {

    const id = document.getElementById("clienteId").value;

    fetch(`${API}/clientes/${id}`, {
        method: "DELETE"
    })
    .then(() => {
        alert("Cliente excluído!");
        document.getElementById("resultadoCliente").innerHTML = "";
    });
}


function cadastrarPedido(e) {
    e.preventDefault();

    const descricao = document.getElementById("descricao").value;
    const valorTotal = document.getElementById("valorTotal").value;
    const clienteId = document.getElementById("pedidoClienteId").value;

    fetch(`${API}/pedidos`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ descricao, valorTotal, clienteId })
    })
    .then(() => alert("Pedido cadastrado!"))
    .catch(err => console.error(err));
}

function buscarPedido() {

    const id = document.getElementById("pedidoId").value;

    fetch(`${API}/pedidos/${id}`)
    .then(res => {
        if (!res.ok) throw new Error("Pedido não encontrado");
        return res.json();
    })
    .then(data => {
        document.getElementById("resultadoPedido").innerHTML = `
            <h3>ID: ${data.id}</h3>
            ${data.descricao} <br>
            Valor: R$ ${data.valorTotal} <br>
            Cliente: ${data.cliente.nome}
        `;
    })
    .catch(() => {
        document.getElementById("resultadoPedido").innerHTML = "Pedido não encontrado";
    });
}

function excluirPedido() {

    const id = document.getElementById("pedidoId").value;

    fetch(`${API}/pedidos/${id}`, {
        method: "DELETE"
    })
    .then(() => {
        alert("Pedido excluído!");
        document.getElementById("resultadoPedido").innerHTML = "";
    });
}