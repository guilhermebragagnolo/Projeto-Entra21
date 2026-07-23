import java.util.List;
import java.util.Scanner;

import dao.ClienteDao;
import dao.PedidoDao;
import dao.ProdutoDao;
import modelos.Cliente;
import modelos.Pedido;
import modelos.Produto;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProdutoDao produtoDao = new ProdutoDao();
        ClienteDao clienteDao = new ClienteDao();
        PedidoDao pedidoDao = new PedidoDao();

        Pedido pedidoAtual = null;

        int opcaoPrincipal;

        do {

            System.out.println("\n==============================");
            System.out.println("      SISTEMA DE VENDAS");
            System.out.println("==============================");
            System.out.println("1 - Produtos");
            System.out.println("2 - Clientes");
            System.out.println("3 - Pedidos");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcaoPrincipal = sc.nextInt();
            sc.nextLine();

            switch (opcaoPrincipal) {

            case 1:

                int opProduto;

                do {

                    System.out.println("\n===== PRODUTOS =====");
                    System.out.println("1 - Cadastrar");
                    System.out.println("2 - Listar");
                    System.out.println("3 - Consultar");
                    System.out.println("4 - Alterar");
                    System.out.println("5 - Excluir");
                    System.out.println("0 - Voltar");
                    System.out.print("Opção: ");

                    opProduto = sc.nextInt();
                    sc.nextLine();

                    switch (opProduto) {

                    case 1:

                        System.out.print("Descrição: ");
                        String descricao = sc.nextLine();

                        System.out.print("Preço: ");
                        double preco = sc.nextDouble();

                        System.out.print("Estoque: ");
                        int estoque = sc.nextInt();

                        Produto produto =
                                new Produto(descricao, preco, estoque);

                        produtoDao.salvar(produto);

                        break;

                    case 2:

                        List<Produto> produtos =
                                produtoDao.consultar();

                        for (Produto p : produtos) {

                            System.out.println(
                                    p.getId()
                                    + " - "
                                    + p.getDescricao()
                                    + " - R$ "
                                    + p.getPreco()
                                    + " - Estoque: "
                                    + p.getEstoque());
                        }

                        break;

                    case 3:

                        System.out.print("ID: ");
                        int idConsultaProduto = sc.nextInt();

                        Produto prod =
                                produtoDao.consultar(idConsultaProduto);

                        if (prod != null) {

                            System.out.println(
                                    "Descrição: "
                                    + prod.getDescricao());

                            System.out.println(
                                    "Preço: "
                                    + prod.getPreco());

                            System.out.println(
                                    "Estoque: "
                                    + prod.getEstoque());
                        } else {

                            System.out.println(
                                    "Produto não encontrado!");
                        }

                        break;

                    case 4:

                        System.out.print("ID do produto: ");
                        int idAltProduto = sc.nextInt();
                        sc.nextLine();

                        Produto alterarProduto =
                                produtoDao.consultar(idAltProduto);

                        if (alterarProduto != null) {

                            System.out.print("Nova descrição: ");
                            alterarProduto.setDescricao(sc.nextLine());

                            System.out.print("Novo preço: ");
                            alterarProduto.setPreco(sc.nextDouble());

                            System.out.print("Novo estoque: ");
                            alterarProduto.setEstoque(sc.nextInt());

                            produtoDao.alterar(alterarProduto);

                        } else {

                            System.out.println(
                                    "Produto não encontrado!");
                        }

                        break;

                    case 5:

                        System.out.print("ID do produto: ");
                        int idExcluirProduto = sc.nextInt();

                        produtoDao.deletar(idExcluirProduto);

                        break;
                    }

                } while (opProduto != 0);

                break;

            case 2:

                int opCliente;

                do {

                    System.out.println("\n===== CLIENTES =====");
                    System.out.println("1 - Cadastrar");
                    System.out.println("2 - Listar");
                    System.out.println("3 - Consultar");
                    System.out.println("4 - Alterar");
                    System.out.println("5 - Excluir");
                    System.out.println("0 - Voltar");
                    System.out.print("Opção: ");

                    opCliente = sc.nextInt();
                    sc.nextLine();

                    switch (opCliente) {

                    case 1:

                        System.out.print("CPF: ");
                        String cpf = sc.nextLine();

                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Rua: ");
                        String rua = sc.nextLine();

                        System.out.print("Número: ");
                        int numero = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Bairro: ");
                        String bairro = sc.nextLine();

                        System.out.print("CEP: ");
                        String cep = sc.nextLine();

                        System.out.print("Cidade: ");
                        String cidade = sc.nextLine();

                        System.out.print("Estado: ");
                        String estado = sc.nextLine();

                        Cliente cliente =
                                new Cliente(
                                        cpf,
                                        nome,
                                        email,
                                        rua,
                                        numero,
                                        bairro,
                                        cep,
                                        cidade,
                                        estado);

                        clienteDao.salvar(cliente);

                        break;

                    case 2:

                        List<Cliente> clientes =
                                clienteDao.consultar();

                        for (Cliente c : clientes) {

                            System.out.println(
                                    c.getId()
                                    + " - "
                                    + c.getNome()
                                    + " - "
                                    + c.getCpf());
                        }

                        break;

                    case 3:

                        System.out.print("ID: ");
                        int idCliente = sc.nextInt();

                        Cliente cli =
                                clienteDao.consultar(idCliente);

                        if (cli != null) {

                            System.out.println(
                                    "Nome: "
                                    + cli.getNome());

                            System.out.println(
                                    "CPF: "
                                    + cli.getCpf());

                        } else {

                            System.out.println(
                                    "Cliente não encontrado!");
                        }

                        break;

                    case 4:

                        System.out.print("ID Cliente: ");
                        int idAlterar = sc.nextInt();
                        sc.nextLine();

                        Cliente clienteAlterar =
                                clienteDao.consultar(idAlterar);

                        if (clienteAlterar != null) {

                            System.out.print("Nome: ");
                            clienteAlterar.setNome(sc.nextLine());

                            System.out.print("Email: ");
                            clienteAlterar.setEmail(sc.nextLine());

                            clienteDao.alterar(clienteAlterar);

                        } else {

                            System.out.println(
                                    "Cliente não encontrado!");
                        }

                        break;

                    case 5:

                        System.out.print("ID Cliente: ");
                        int deletar = sc.nextInt();

                        clienteDao.deletar(deletar);

                        break;
                    }

                } while (opCliente != 0);

                break;

            case 3:

                int opPedido;

                do {

                    System.out.println("\n===== PEDIDOS =====");
                    System.out.println("1 - Novo Pedido");
                    System.out.println("2 - Adicionar Produto");
                    System.out.println("3 - Remover Produto");
                    System.out.println("4 - Finalizar Pedido");
                    System.out.println("5 - Mostrar Pedido");
                    System.out.println("0 - Voltar");
                    System.out.print("Opção: ");

                    opPedido = sc.nextInt();
                    sc.nextLine();

                    switch (opPedido) {

                    case 1:

                        System.out.print(
                                "ID Cliente: ");

                        int idCli =
                                sc.nextInt();

                        Cliente c =
                                clienteDao.consultar(idCli);

                        if (c != null) {

                            pedidoAtual =
                                    new Pedido();

                            pedidoAtual.setCliente(c);

                            System.out.println(
                                    "Pedido criado!");
                        }

                        break;

                    case 2:

                        if (pedidoAtual != null) {

                            System.out.print(
                                    "ID Produto: ");

                            int idProd =
                                    sc.nextInt();

                            Produto p =
                                    produtoDao.consultar(idProd);

                            if (p != null) {

                                pedidoAtual.adicionarProduto(p);

                                System.out.println(
                                        "Produto adicionado!");
                            }
                        }

                        break;

                    case 3:

                        if (pedidoAtual != null &&
                            !pedidoAtual.getProdutos().isEmpty()) {

                            Produto remover =
                                    pedidoAtual
                                    .getProdutos()
                                    .get(0);

                            pedidoAtual
                            .removerProduto(remover);

                            System.out.println(
                                    "Produto removido!");
                        }

                        break;

                    case 4:

                        if (pedidoAtual != null) {

                            pedidoAtual.finalizarPedido();

                            pedidoDao.salvar(
                                    pedidoAtual);

                            System.out.println(
                                    "Pedido finalizado!");
                        }

                        break;

                    case 5:

                        if (pedidoAtual != null) {

                            System.out.println(
                                    "Cliente: "
                                    + pedidoAtual
                                    .getCliente()
                                    .getNome());

                            System.out.println(
                                    "Data: "
                                    + pedidoAtual
                                    .getData());

                            System.out.println(
                                    "Status: "
                                    + pedidoAtual
                                    .getStatus());

                            for (Produto p :
                                    pedidoAtual.getProdutos()) {

                                System.out.println(
                                        p.getDescricao());
                            }
                        }

                        break;
                    }

                } while (opPedido != 0);

                break;

            case 0:

                System.out.println(
                        "Sistema encerrado.");

                break;
            }

        } while (opcaoPrincipal != 0);

        sc.close();
    }
}