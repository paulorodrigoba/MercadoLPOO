import Cliente.Cliente;
import Produto.Produto;
import Venda.Venda; // 1. IMPORTANDO A CLASSE VENDA

public class Principal {
    public static void main(String[] args) {
        // --- OBJETOS EXISTENTES DAS PARTES 1 E 2 ---
        // 1. Criando o cliente
        Cliente cliente1 = new Cliente("João da Silva", "111.222.333-44", "joao.silva@email.com", 35);

        // 2. Criando os produtos com estoque inicial
        Produto produto1 = new Produto("Arroz Tipo 1 (5kg)", "ARZ001", 25.50, 50);
        Produto produto2 = new Produto("Óleo de Soja (900ml)", "OLS002", 8.99, 120);
        Produto produto3 = new Produto("Café em Pó (500g)", "CAF003", 15.00, 80);

        System.out.println("--- Estoque Inicial ---");
        produto1.exibirDetalhesProduto();
        produto2.exibirDetalhesProduto();
        produto3.exibirDetalhesProduto();


        // --- SIMULANDO UMA VENDA ---
        System.out.println("\n\n--- INICIANDO UMA NOVA VENDA ---");

        // 3. Criando uma venda e associando ao cliente1
        Venda venda1 = new Venda(cliente1);

        // 4. Adicionando produtos à venda
        venda1.adicionarProduto(produto1, 2);  // Cliente quer 2 pacotes de arroz
        venda1.adicionarProduto(produto2, 3);  // 3 garrafas de óleo
        venda1.adicionarProduto(produto3, 1);  // 1 pacote de café
        venda1.adicionarProduto(produto1, 1);  // Ops, lembrou que precisava de mais 1 arroz

        // Tentando adicionar um produto sem estoque suficiente
        venda1.adicionarProduto(produto3, 100); // Tentando comprar 100 cafés, mas só tem 80

        // 5. Finalizando a venda e exibindo o recibo
        venda1.finalizarVenda();


        // --- VERIFICANDO O ESTOQUE FINAL ---
        System.out.println("\n\n--- Estoque Final Pós-Venda ---");
        produto1.exibirDetalhesProduto(); // Estoque deve ter diminuído em 3
        produto2.exibirDetalhesProduto(); // Estoque deve ter diminuído em 3
        produto3.exibirDetalhesProduto(); // Estoque deve ter diminuído em 1
    }
}