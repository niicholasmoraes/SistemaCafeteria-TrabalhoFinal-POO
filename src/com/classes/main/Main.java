package com.classes.main;

import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;
import java.sql.Connection;
import com.classes.BO.*;
import com.classes.DTO.*;
import com.classes.Conexao.Conexao;

public class Main {
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Connection conn = Conexao.conectar();
            conn.close();
        } catch (Exception e) {
            System.out.println("Nao foi possivel conectar ao MySQL: " + e.getMessage());
            System.out.println("Confira o banco cafeteria, o driver e a classe Conexao.");
            return;
        }
        int opcao;
        do {
            titulo("SISTEMA DE GERENCIAMENTO DE CAFETERIA");
            System.out.println("1 - Clientes");
            System.out.println("2 - Funcionarios");
            System.out.println("3 - Fornecedores");
            System.out.println("4 - Produtos");
            System.out.println("5 - Ingredientes");
            System.out.println("6 - Receitas (produto e ingrediente)");
            System.out.println("7 - Pedidos");
            System.out.println("8 - Vendas");
            System.out.println("9 - Relatorios e graficos");
            System.out.println("10 - Listar pessoas (polimorfismo)");
            System.out.println("0 - Sair");
            opcao = lerInt("Opcao: ");
            switch (opcao) {
                case 1: menuCliente(); break;
                case 2: menuFuncionario(); break;
                case 3: menuFornecedor(); break;
                case 4: menuProduto(); break;
                case 5: menuIngrediente(); break;
                case 6: menuReceita(); break;
                case 7: menuPedidos(); break;
                case 8: menuVendas(); break;
                case 9: menuRelatorios(); break;
                case 10: listarPessoas(); break;
                case 0: System.out.println("Sistema encerrado."); break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
        in.close();
    }

    private static void titulo(String texto) {
        System.out.println("\n============================================================");
        System.out.println("  " + texto);
        System.out.println("============================================================");
    }
    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return in.nextLine().trim();
    }
    private static int lerInt(String mensagem) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(mensagem));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro.");
            }
        }
    }
    private static double lerDouble(String mensagem) {
        while (true) {
            try {
                double valor = Double.parseDouble(lerTexto(mensagem).replace(',', '.'));
                if (!Double.isNaN(valor) && !Double.isInfinite(valor)) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido.");
            }
        }
    }
    private static LocalDate lerData(String mensagem, LocalDate padrao) {
        while (true) {
            String texto = lerTexto(mensagem);
            if (texto.isEmpty()) {
                return padrao;
            }
            try {
                return LocalDate.parse(texto);
            } catch (Exception e) {
                System.out.println("Use o formato AAAA-MM-DD.");
            }
        }
    }
    private static void resultado(boolean sucesso) {
        if (sucesso) {
            System.out.println("Operacao realizada com sucesso!");
        } else {
            System.out.println("Operacao nao realizada. Confira os dados e os avisos acima.");
        }
    }
    private static void listar(List<?> lista) {
        if (lista == null) {
            System.out.println("Nao foi possivel consultar.");
        } else if (lista.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        } else {
            for (Object objeto : lista) {
                System.out.println(objeto);
            }
        }
    }
    private static int menuCadastro(String nome) {
        titulo(nome);
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Listar");
        System.out.println("3 - Consultar por codigo");
        System.out.println("4 - Alterar");
        System.out.println("5 - Excluir");
        System.out.println("0 - Voltar");
        return lerInt("Opcao: ");
    }

    private static void menuCliente() {
        ClienteBO bo = new ClienteBO();
        int opcao;
        do {
            opcao = menuCadastro("CLIENTE");
            switch (opcao) {
                case 1: {
                    Cliente objeto = new Cliente();
                    if (preencherCliente(objeto)) {
                        resultado(bo.inserir(objeto));
                    }
                    break;
                }
                case 2:
                    listar(bo.pesquisarTodos());
                    break;
                case 3: {
                    Cliente objeto = bo.procurarPorCodigo(new Cliente(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println(objeto);
                    }
                    break;
                }
                case 4: {
                    Cliente objeto = bo.procurarPorCodigo(new Cliente(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println("Atual: " + objeto);
                        if (preencherCliente(objeto)) {
                            resultado(bo.alterar(objeto));
                        }
                    }
                    break;
                }
                case 5: {
                    int codigo = lerInt("Codigo: ");
                    if (lerTexto("Confirma exclusao? (S/N): ").equalsIgnoreCase("S")) {
                        resultado(bo.excluir(new Cliente(codigo)));
                    }
                    break;
                }
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static boolean preencherCliente(Cliente objeto) {
        objeto.setNome(lerTexto("Nome: "));
        objeto.setTelefone(lerTexto("Telefone: "));
        return true;
    }

    private static void menuFuncionario() {
        FuncionarioBO bo = new FuncionarioBO();
        int opcao;
        do {
            opcao = menuCadastro("FUNCIONARIO");
            switch (opcao) {
                case 1: {
                    Funcionario objeto = new Funcionario();
                    if (preencherFuncionario(objeto)) {
                        resultado(bo.inserir(objeto));
                    }
                    break;
                }
                case 2:
                    listar(bo.pesquisarTodos());
                    break;
                case 3: {
                    Funcionario objeto = bo.procurarPorCodigo(new Funcionario(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println(objeto);
                    }
                    break;
                }
                case 4: {
                    Funcionario objeto = bo.procurarPorCodigo(new Funcionario(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println("Atual: " + objeto);
                        if (preencherFuncionario(objeto)) {
                            resultado(bo.alterar(objeto));
                        }
                    }
                    break;
                }
                case 5: {
                    int codigo = lerInt("Codigo: ");
                    if (lerTexto("Confirma exclusao? (S/N): ").equalsIgnoreCase("S")) {
                        resultado(bo.excluir(new Funcionario(codigo)));
                    }
                    break;
                }
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static boolean preencherFuncionario(Funcionario objeto) {
        objeto.setNome(lerTexto("Nome: "));
        objeto.setTelefone(lerTexto("Telefone: "));
        objeto.setCargo(lerTexto("Cargo: "));
        return true;
    }

    private static void menuFornecedor() {
        FornecedorBO bo = new FornecedorBO();
        int opcao;
        do {
            opcao = menuCadastro("FORNECEDOR");
            switch (opcao) {
                case 1: {
                    Fornecedor objeto = new Fornecedor();
                    if (preencherFornecedor(objeto)) {
                        resultado(bo.inserir(objeto));
                    }
                    break;
                }
                case 2:
                    listar(bo.pesquisarTodos());
                    break;
                case 3: {
                    Fornecedor objeto = bo.procurarPorCodigo(new Fornecedor(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println(objeto);
                    }
                    break;
                }
                case 4: {
                    Fornecedor objeto = bo.procurarPorCodigo(new Fornecedor(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println("Atual: " + objeto);
                        if (preencherFornecedor(objeto)) {
                            resultado(bo.alterar(objeto));
                        }
                    }
                    break;
                }
                case 5: {
                    int codigo = lerInt("Codigo: ");
                    if (lerTexto("Confirma exclusao? (S/N): ").equalsIgnoreCase("S")) {
                        resultado(bo.excluir(new Fornecedor(codigo)));
                    }
                    break;
                }
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static boolean preencherFornecedor(Fornecedor objeto) {
        objeto.setNome(lerTexto("Nome: "));
        objeto.setTelefone(lerTexto("Telefone: "));
        return true;
    }

    private static void menuProduto() {
        ProdutoBO bo = new ProdutoBO();
        int opcao;
        do {
            opcao = menuCadastro("PRODUTO");
            switch (opcao) {
                case 1: {
                    Produto objeto = new Produto();
                    if (preencherProduto(objeto)) {
                        resultado(bo.inserir(objeto));
                    }
                    break;
                }
                case 2:
                    listar(bo.pesquisarTodos());
                    break;
                case 3: {
                    Produto objeto = bo.procurarPorCodigo(new Produto(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println(objeto);
                    }
                    break;
                }
                case 4: {
                    Produto objeto = bo.procurarPorCodigo(new Produto(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println("Atual: " + objeto);
                        if (preencherProduto(objeto)) {
                            resultado(bo.alterar(objeto));
                        }
                    }
                    break;
                }
                case 5: {
                    int codigo = lerInt("Codigo: ");
                    if (lerTexto("Confirma exclusao? (S/N): ").equalsIgnoreCase("S")) {
                        resultado(bo.excluir(new Produto(codigo)));
                    }
                    break;
                }
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static boolean preencherProduto(Produto objeto) {
        objeto.setNome(lerTexto("Nome: "));
        objeto.setPreco(lerDouble("Preco (R$): "));
        if (objeto.getCodigo() == 0) {
            int tipo = lerInt("Tipo (1-Pronto / 2-Preparado): ");
            if (tipo == 1) {
                objeto.setTipo(TipoProduto.PRONTO);
            } else if (tipo == 2) {
                objeto.setTipo(TipoProduto.PREPARADO);
            } else {
                System.out.println("Tipo invalido.");
                return false;
            }
        }
        objeto.setEstoqueMinimo(lerInt("Estoque minimo (unidades): "));
        if (objeto.getTipo() == TipoProduto.PRONTO) {
            objeto.setEstoque(lerInt("Estoque atual (unidades): "));
            FornecedorBO bo = new FornecedorBO();
            listar(bo.pesquisarTodos());
            objeto.setFornecedor(new Fornecedor(lerInt("Codigo do fornecedor: ")));
        } else {
            objeto.setEstoque(0);
            objeto.setFornecedor(null);
            System.out.println("Cadastre os ingredientes no menu Receitas.");
        }
        return true;
    }

    private static void menuIngrediente() {
        IngredienteBO bo = new IngredienteBO();
        int opcao;
        do {
            opcao = menuCadastro("INGREDIENTE");
            switch (opcao) {
                case 1: {
                    Ingrediente objeto = new Ingrediente();
                    if (preencherIngrediente(objeto)) {
                        resultado(bo.inserir(objeto));
                    }
                    break;
                }
                case 2:
                    listar(bo.pesquisarTodos());
                    break;
                case 3: {
                    Ingrediente objeto = bo.procurarPorCodigo(new Ingrediente(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println(objeto);
                    }
                    break;
                }
                case 4: {
                    Ingrediente objeto = bo.procurarPorCodigo(new Ingrediente(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println("Atual: " + objeto);
                        if (preencherIngrediente(objeto)) {
                            resultado(bo.alterar(objeto));
                        }
                    }
                    break;
                }
                case 5: {
                    int codigo = lerInt("Codigo: ");
                    if (lerTexto("Confirma exclusao? (S/N): ").equalsIgnoreCase("S")) {
                        resultado(bo.excluir(new Ingrediente(codigo)));
                    }
                    break;
                }
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static boolean preencherIngrediente(Ingrediente objeto) {
        objeto.setNome(lerTexto("Nome: "));
        if (objeto.getCodigo() == 0) {
            objeto.setUnidade(lerTexto("Unidade (g, ml, un): "));
        } else {
            System.out.println("Unidade mantida: " + objeto.getUnidade());
        }
        objeto.setEstoque(lerDouble("Estoque atual: "));
        objeto.setEstoqueMinimo(lerDouble("Estoque minimo: "));
        FornecedorBO bo = new FornecedorBO();
        listar(bo.pesquisarTodos());
        objeto.setFornecedor(new Fornecedor(lerInt("Codigo do fornecedor: ")));
        return true;
    }

    private static void menuReceita() {
        ReceitaBO bo = new ReceitaBO();
        int opcao;
        do {
            opcao = menuCadastro("RECEITA");
            switch (opcao) {
                case 1: {
                    Receita objeto = new Receita();
                    if (preencherReceita(objeto)) {
                        resultado(bo.inserir(objeto));
                    }
                    break;
                }
                case 2:
                    listar(bo.pesquisarTodos());
                    break;
                case 3: {
                    Receita objeto = bo.procurarPorCodigo(new Receita(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println(objeto);
                    }
                    break;
                }
                case 4: {
                    Receita objeto = bo.procurarPorCodigo(new Receita(lerInt("Codigo: ")));
                    if (objeto == null) {
                        System.out.println("Registro nao encontrado.");
                    } else {
                        System.out.println("Atual: " + objeto);
                        if (preencherReceita(objeto)) {
                            resultado(bo.alterar(objeto));
                        }
                    }
                    break;
                }
                case 5: {
                    int codigo = lerInt("Codigo: ");
                    if (lerTexto("Confirma exclusao? (S/N): ").equalsIgnoreCase("S")) {
                        resultado(bo.excluir(new Receita(codigo)));
                    }
                    break;
                }
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static boolean preencherReceita(Receita objeto) {
        ProdutoBO produtoBO = new ProdutoBO();
        listar(produtoBO.pesquisarTodos());
        objeto.setProduto(new Produto(lerInt("Codigo do produto PREPARADO: ")));
        IngredienteBO ingredienteBO = new IngredienteBO();
        listar(ingredienteBO.pesquisarTodos());
        objeto.setIngrediente(new Ingrediente(lerInt("Codigo do ingrediente: ")));
        objeto.setQuantidade(lerDouble("Quantidade consumida por unidade do produto: "));
        return true;
    }

    private static void listarPessoas() {
        titulo("PESSOAS CADASTRADAS");
        ClienteBO clienteBO = new ClienteBO();
        FuncionarioBO funcionarioBO = new FuncionarioBO();
        List<Cliente> clientes = clienteBO.pesquisarTodos();
        List<Funcionario> funcionarios = funcionarioBO.pesquisarTodos();
        if (clientes != null) {
            for (Pessoa pessoa : clientes) {
                System.out.println(pessoa);
            }
        }
        if (funcionarios != null) {
            for (Pessoa pessoa : funcionarios) {
                System.out.println(pessoa);
            }
        }
    }
    private static void menuPedidos() {
        PedidoBO bo = new PedidoBO();
        int opcao;
        do {
            titulo("PEDIDOS");
            System.out.println("1 - Registrar pedido");
            System.out.println("2 - Listar pedidos");
            System.out.println("3 - Detalhar pedido");
            System.out.println("4 - Cancelar pedido aberto");
            System.out.println("0 - Voltar");
            opcao = lerInt("Opcao: ");
            switch (opcao) {
                case 1: registrarPedido(bo); break;
                case 2: listar(bo.pesquisarTodos()); break;
                case 3: mostrarPedido(bo.procurarPorCodigo(new Pedido(lerInt("Codigo do pedido: ")))); break;
                case 4: resultado(bo.cancelar(new Pedido(lerInt("Codigo do pedido: ")))); break;
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static void registrarPedido(PedidoBO bo) {
        ClienteBO clienteBO = new ClienteBO();
        FuncionarioBO funcionarioBO = new FuncionarioBO();
        ProdutoBO produtoBO = new ProdutoBO();
        listar(clienteBO.pesquisarTodos());
        Cliente cliente = clienteBO.procurarPorCodigo(new Cliente(lerInt("Codigo do cliente: ")));
        listar(funcionarioBO.pesquisarTodos());
        Funcionario funcionario = funcionarioBO.procurarPorCodigo(new Funcionario(lerInt("Codigo do funcionario: ")));
        if (cliente == null || funcionario == null) {
            System.out.println("Cliente ou funcionario inexistente.");
            return;
        }
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFuncionario(funcionario);
        pedido.setData(LocalDate.now());
        listar(produtoBO.pesquisarTodos());
        int codigo;
        do {
            codigo = lerInt("Codigo do produto (0 para concluir): ");
            if (codigo > 0) {
                Produto produto = produtoBO.procurarPorCodigo(new Produto(codigo));
                if (produto == null) {
                    System.out.println("Produto nao encontrado.");
                } else {
                    int quantidade = lerInt("Quantidade: ");
                    if (!pedido.adicionarItem(new ItemPedido(produto, quantidade, produto.getPreco()))) {
                        System.out.println("Quantidade invalida ou produto ja incluido. Informe cada produto uma vez.");
                    }
                }
            }
        } while (codigo != 0);
        mostrarPedido(pedido);
        if (lerTexto("Registrar pedido? (S/N): ").equalsIgnoreCase("S")) {
            boolean sucesso = bo.inserir(pedido);
            resultado(sucesso);
            if (sucesso) {
                System.out.println("Codigo do novo pedido: " + pedido.getCodigo());
            }
        }
    }
    private static void mostrarPedido(Pedido pedido) {
        if (pedido == null) {
            System.out.println("Pedido nao encontrado.");
            return;
        }
        System.out.println(pedido);
        System.out.println("Atendente: " + pedido.getFuncionario().getNome());
        for (ItemPedido item : pedido.getItens()) {
            System.out.printf("%-24s %3d x R$ %7.2f = R$ %8.2f%n", item.getProduto().getNome(), item.getQuantidade(), item.getPrecoUnitario(), item.calcularSubtotal());
        }
        System.out.printf("TOTAL: R$ %.2f%n", pedido.calcularTotal());
    }
    private static void menuVendas() {
        VendaBO bo = new VendaBO();
        int opcao;
        do {
            titulo("VENDAS");
            System.out.println("1 - Finalizar pedido e registrar pagamento");
            System.out.println("2 - Listar vendas");
            System.out.println("0 - Voltar");
            opcao = lerInt("Opcao: ");
            switch (opcao) {
                case 1: finalizarVenda(bo); break;
                case 2: {
                    List<Venda> vendas = bo.pesquisarTodos();
                    if (vendas == null || vendas.isEmpty()) {
                        listar(vendas);
                    } else {
                        for (Venda venda : vendas) {
                            System.out.printf("%s | R$ %.2f%n", venda, venda.calcularTotal());
                        }
                    }
                    break;
                }
                case 0: break;
                default: System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }
    private static void finalizarVenda(VendaBO bo) {
        PedidoBO pedidoBO = new PedidoBO();
        List<Pedido> pedidos = pedidoBO.pesquisarTodos();
        if (pedidos == null) {
            return;
        }
        System.out.println("Pedidos abertos:");
        for (Pedido pedido : pedidos) {
            if (pedido.getStatus() == StatusPedido.ABERTO) {
                System.out.println(pedido);
            }
        }
        Pedido pedido = pedidoBO.procurarPorCodigo(new Pedido(lerInt("Codigo do pedido: ")));
        if (pedido == null || pedido.getStatus() != StatusPedido.ABERTO) {
            System.out.println("Pedido nao esta aberto.");
            return;
        }
        mostrarPedido(pedido);
        System.out.println("1-PIX  2-DINHEIRO  3-DEBITO  4-CREDITO");
        int opcao = lerInt("Pagamento: ");
        FormaPagamento forma;
        switch (opcao) {
            case 1: forma = FormaPagamento.PIX; break;
            case 2: forma = FormaPagamento.DINHEIRO; break;
            case 3: forma = FormaPagamento.DEBITO; break;
            case 4: forma = FormaPagamento.CREDITO; break;
            default: System.out.println("Forma invalida."); return;
        }
        if (lerTexto("Confirmar venda? (S/N): ").equalsIgnoreCase("S")) {
            Venda venda = new Venda(pedido, LocalDate.now(), forma);
            boolean sucesso = bo.inserir(venda);
            resultado(sucesso);
            if (sucesso) {
                System.out.printf("Venda %d | Total R$ %.2f | Estoque atualizado.%n", venda.getCodigo(), venda.calcularTotal());
            }
        }
    }

    private static void menuRelatorios() {
        RelatorioBO bo = new RelatorioBO();
        int opcao;
        do {
            titulo("RELATORIOS E GRAFICOS");
            System.out.println("1 - Faturamento diario");
            System.out.println("2 - Faturamento semanal");
            System.out.println("3 - Faturamento mensal");
            System.out.println("4 - Ranking de produtos vendidos");
            System.out.println("5 - Pedidos por dia");
            System.out.println("6 - Produtos com estoque baixo ou esgotado");
            System.out.println("7 - Ingredientes com estoque baixo ou esgotado");
            System.out.println("8 - Vendas por forma de pagamento");
            System.out.println("9 - Historico de compras do cliente");
            System.out.println("0 - Voltar");
            opcao = lerInt("Opcao: ");
            if (opcao >= 1 && opcao <= 5 || opcao == 8) {
                LocalDate hoje = LocalDate.now();
                LocalDate inicio = lerData("Inicio AAAA-MM-DD (Enter: ultimos 90 dias): ", hoje.minusDays(89));
                LocalDate fim = lerData("Fim AAAA-MM-DD (Enter: hoje): ", hoje);
                if (inicio.isAfter(fim)) {
                    System.out.println("Periodo invalido.");
                    continue;
                }
                System.out.println("Periodo: " + inicio + " a " + fim);
                switch (opcao) {
                    case 1: titulo("FATURAMENTO DIARIO"); grafico(bo.faturamentoDiario(inicio, fim), true); break;
                    case 2: titulo("FATURAMENTO SEMANAL"); grafico(bo.faturamentoSemanal(inicio, fim), true); break;
                    case 3: titulo("FATURAMENTO MENSAL"); grafico(bo.faturamentoMensal(inicio, fim), true); break;
                    case 4: titulo("PRODUTOS MAIS VENDIDOS"); grafico(bo.produtosMaisVendidos(inicio, fim), false); break;
                    case 5: titulo("PEDIDOS POR DIA (todos os status)"); grafico(bo.pedidosPorPeriodo(inicio, fim), false); break;
                    case 8:
                        titulo("FATURAMENTO POR PAGAMENTO"); grafico(bo.vendasPorPagamento(inicio, fim), true);
                        titulo("QUANTIDADE DE VENDAS POR PAGAMENTO"); grafico(bo.quantidadePorPagamento(inicio, fim), false);
                        break;
                }
            } else {
                switch (opcao) {
                    case 6: titulo("ALERTAS - PRODUTOS (unidades disponiveis)"); alertas(bo.estoqueProdutos()); break;
                    case 7: titulo("ALERTAS - INGREDIENTES"); alertas(bo.estoqueIngredientes()); break;
                    case 9: {
                        ClienteBO clienteBO = new ClienteBO();
                        listar(clienteBO.pesquisarTodos());
                        int codigo = lerInt("Codigo do cliente: ");
                        if (clienteBO.procurarPorCodigo(new Cliente(codigo)) == null) {
                            System.out.println("Cliente inexistente.");
                        } else {
                            titulo("HISTORICO DE COMPRAS (somente vendas)");
                            tabelaHistorico(bo.historicoCliente(codigo));
                        }
                        break;
                    }
                    case 0: break;
                    default: System.out.println("Opcao invalida.");
                }
            }
        } while (opcao != 0);
    }
    // Grafico proporcional: a maior barra tem 25 caracteres.
    private static void grafico(List<LinhaRelatorio> linhas, boolean dinheiro) {
        if (linhas == null || linhas.isEmpty()) {
            listar(linhas);
            return;
        }
        double maximo = 0;
        double total = 0;
        for (LinhaRelatorio linha : linhas) {
            if (linha.getValor() > maximo) {
                maximo = linha.getValor();
            }
            total += linha.getValor();
        }
        for (LinhaRelatorio linha : linhas) {
            int tamanho = 0;
            if (maximo > 0) {
                tamanho = (int) Math.round(linha.getValor() / maximo * 25);
            }
            System.out.printf("%-22s | ", linha.getDescricao());
            for (int i = 0; i < tamanho; i++) {
                System.out.print("#");
            }
            for (int i = tamanho; i < 25; i++) {
                System.out.print(" ");
            }
            if (dinheiro) {
                System.out.printf(" | R$ %.2f%n", linha.getValor());
            } else {
                System.out.printf(" | %.0f%n", linha.getValor());
            }
        }
        if (dinheiro) {
            System.out.printf("TOTAL: R$ %.2f%n", total);
        } else {
            System.out.printf("TOTAL: %.0f%n", total);
        }
    }
    private static void alertas(List<LinhaRelatorio> linhas) {
        if (linhas == null) {
            listar(linhas);
        } else if (linhas.isEmpty()) {
            System.out.println("Nenhum item com estoque baixo.");
        } else {
            for (LinhaRelatorio linha : linhas) {
                String situacao = "BAIXO";
                if (linha.getValor() == 0) {
                    situacao = "ESGOTADO";
                }
                System.out.printf("%-24s | %8.2f | %s%n", linha.getDescricao(), linha.getValor(), situacao);
            }
        }
    }
    private static void tabelaHistorico(List<LinhaRelatorio> linhas) {
        if (linhas == null || linhas.isEmpty()) {
            listar(linhas);
            return;
        }
        double total = 0;
        for (LinhaRelatorio linha : linhas) {
            System.out.printf("%s | R$ %.2f%n", linha.getDescricao(), linha.getValor());
            total += linha.getValor();
        }
        System.out.printf("TOTAL DE COMPRAS: R$ %.2f%n", total);
    }
}
