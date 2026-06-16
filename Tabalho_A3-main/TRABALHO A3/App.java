import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
    
        Scanner entrada = new Scanner(System.in);
        int operacao;  
        ArrayList<Produto> listaProdutos = Funcoes.carregarDoArquivo();  
        do{   // do while funciona de forma que o codigo continue rodando enquanto certa condiçao nao for atendida

        Funcoes.menu(); // puxa a funçao menu do objeto funçoes
        System.out.print("Digite qual operação você quer entrar: ");
        operacao = entrada.nextInt();  // cria a variavel operacao para se utilizar o switch em casos diferentes
        entrada.nextLine(); // evita que o Java pule o próximo texto

    switch (operacao) {
    
    case 1: // CADASTRAR
        System.out.print("Digite o nome do produto: ");
        String nome = entrada.nextLine();

        System.out.print("Digite o valor unitário: ");
        Double valor = entrada.nextDouble();
        
        System.out.print("Digite a quantidade: ");
        int quantidade = entrada.nextInt();

        
        boolean produtoExiste = false;

        // Verifica se o produto já está cadastrado
        for (Produto p : listaProdutos) {

            if (p.getProduto().equalsIgnoreCase(nome)) {

            p.setQuantidade(p.getQuantidade() + quantidade);

            Funcoes.salvarNoArquivo(listaProdutos);
            
            System.out.println("\nProduto já existente!");
            System.out.println("Quantidade atualizada para: " + p.getQuantidade());

            produtoExiste = true;
            break;
            }
        }

        // Se não existir, cria um novo produto
            if (!produtoExiste) {

            Produto novoProduto = new Produto(nome, quantidade, valor);

            listaProdutos.add(novoProduto);

            Funcoes.salvarNoArquivo(listaProdutos);

            System.out.println("\nProduto cadastrado com sucesso!");
        }

            System.out.println(" ");
            
            break;
        
    case 2: // LISTAR
        
        Funcoes.listarProdutos(listaProdutos);
        
        Funcoes.continuar(entrada);

        break;
        
    case 3: // ATUALIZAR
        Funcoes.listarProdutos(listaProdutos);
        System.out.println("--- ATUALIZAR PRODUTO ---");
        if (listaProdutos.isEmpty()) {
            System.out.println("Não há produtos cadastrados para atualizar.");
            System.out.println(" ");
        } else {
            System.out.print("Digite a posição do produto que você quer atualizar: ");
            int indexAtualizar = entrada.nextInt();
            entrada.nextLine(); // Limpa o buffer
            
            // Validação: garante que o índice digitado existe na lista
            if (indexAtualizar >= 0 && indexAtualizar < listaProdutos.size()) {
                System.out.print("Digite o novo nome do produto: ");
                String novoNome = entrada.nextLine();
                
                System.out.print("Digite a nova quantidade: ");
                int novaQtd = entrada.nextInt();
                
                // pegamos o produto daquela posição e alteramos seus dados com os Setters
                Produto p = listaProdutos.get(indexAtualizar);
                p.setProduto(novoNome);
                p.setQuantidade(novaQtd);
                
                Funcoes.salvarNoArquivo(listaProdutos);

                System.out.println("\nProduto atualizado com sucesso!");
                System.out.println(" ");
            } else {
                System.out.println("Posição inválida! Produto não encontrado.");
                System.out.println(" ");
            }
        }

        break;
        
    case 4: // EXCLUIR
        Funcoes.listarProdutos(listaProdutos);
        System.out.println("--- EXCLUIR PRODUTO ---");
        if (listaProdutos.isEmpty()) {
            System.out.println("Não há produtos cadastrados para excluir.");
            System.out.println(" ");
        } else {
            System.out.print("Digite a posição do produto que deseja excluir: ");
            int indexExcluir = entrada.nextInt();
            
            // Validação: garante que o índice digitado existe na lista
            if (indexExcluir >= 0 && indexExcluir < listaProdutos.size()) {
                // Remove o produto do ArrayList usando a posição
                listaProdutos.remove(indexExcluir);

                Funcoes.salvarNoArquivo(listaProdutos);
                
                System.out.println("\nProduto excluído com sucesso!");
                System.out.println(" ");
            } else {
                System.out.println("Posição inválida! Produto não encontrado.");
                System.out.println(" ");
            }
        }
        break;

    case 5: // BUSCAR PRODUTO

    System.out.println("--- BUSCAR PRODUTO ---");

    if (listaProdutos.isEmpty()) {

        System.out.println("Não há produtos cadastrados.");
        System.out.println(" ");

    } else {


        System.out.print("Digite o nome do produto: ");
        String busca = entrada.nextLine();

        boolean encontrado = false;

        for (Produto p : listaProdutos) {

            if (p.getProduto().equalsIgnoreCase(busca)) {

                System.out.println("\n=== PRODUTO ENCONTRADO ===");
                System.out.println("Nome: " + p.getProduto());
                System.out.println("Quantidade: " + p.getQuantidade());
                System.out.println("Valor Unitário: R$ " + p.getValor());
                System.out.println("Valor Total: R$ " + p.valorTotal());
                System.out.println(" ");

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {

            System.out.println("\nProduto não encontrado.");
            System.out.println(" ");
        }
    }
        Funcoes.continuar(entrada);
    break;

        
    case 0: // SAIR
        System.out.println("Parando o funcionamento...");
        break;
        
    default: 
        System.out.println(" ");
        System.out.println("Opção inválida! Tente novamente.");
        System.out.println(" ");
        break;
}

    }while (operacao != 0); // enquanto nao for selecionado o caso 0 o codigo continuara rodando sempre que um caso é encerrado
        entrada.close();  
        System.out.println("Sistema encerrado.");
    }
}
