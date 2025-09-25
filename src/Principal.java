import Cliente.Cliente;
import Produto.Produto;

public class Principal {
    public static void main(String[] args) {
        // --- CÓDIGO DO CLIENTE DA PARTE 1 ---
        System.out.println("Criando o primeiro cliente...");
        Cliente cliente1 = new Cliente("João da Silva", "111.222.333-44", "joao.silva@email.com", 35);
        cliente1.exibirDadosCliente();

        // --- NOVO CÓDIGO PARA TESTAR A CLASSE PRODUTO ---
        System.out.println("\n--- Gerenciando Produtos ---");

        // Criando dois objetos da classe Produto
        Produto produto1 = new Produto("Arroz Tipo 1 (5kg)", "ARZ001", 25.50, 50);
        Produto produto2 = new Produto("Óleo de Soja (900ml)", "OLS002", 8.99, 120);

        System.out.println("\nExibindo detalhes iniciais dos produtos:");
        produto1.exibirDetalhesProduto();
        produto2.exibirDetalhesProduto();

        // Simulando a chegada de mais arroz no estoque
        System.out.println("\nAdicionando 20 unidades ao estoque de Arroz...");
        produto1.adicionarEstoque(20);

        // Simulando uma venda de óleo
        System.out.println("\nVendendo 30 unidades de Óleo de Soja...");
        produto2.removerEstoque(30);

        // Tentando vender mais arroz do que há no estoque (para testar a lógica de erro)
        System.out.println("\nTentando vender 100 unidades de Arroz (mais do que o estoque)...");
        produto1.removerEstoque(100);

        System.out.println("\nExibindo detalhes finais dos produtos:");
        produto1.exibirDetalhesProduto();
        produto2.exibirDetalhesProduto();
    }
}