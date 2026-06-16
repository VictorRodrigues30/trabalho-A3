import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Funcoes {
    private static final String ARQUIVO = "produtos.txt";
    
    // Salvar a lista inteira no arquivo .txt
    public static void salvarNoArquivo(ArrayList<Produto> lista) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO))) {
        for (Produto p : lista) {
            writer.println(p.getProduto() + ";" + p.getQuantidade() + ";" + p.getValor());
        }
        } catch (IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    // Carregar o arquivo para o ArrayList ao iniciar
    public static ArrayList<Produto> carregarDoArquivo() {
        ArrayList<Produto> lista = new ArrayList<>();
        File file = new File(ARQUIVO);
            if (!file.exists()) return lista; // Se o arquivo  não existir, retorna a lista vazia
        try (BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                try {
                String[] dados = linha.split(";");
                if (dados.length == 3) {
                    String nome = dados[0];
                    int qtd = Integer.parseInt(dados[1]);
                    double valor = Double.parseDouble(dados[2]);
                    
                    lista.add(new Produto(nome, qtd, valor));
                }
            } catch (NumberFormatException e) {
                // Se a linha estiver mal formatada, 
                // o programa pula essa linha e continua.
                System.out.println("Aviso: Linha ignorada por formato inválido: " + linha);
            }
            }
        } catch (IOException e) {
        System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        return lista;
    }



    public static void menu(){ // funçao criada para chamar o menu sempre que se precisar sem ficar repetindo linhas e linhas de codigo
       
        String[] menuItens = {
            "--- MENU DE OPERAÇÕES ---",                //tranforma todo o menu em linhas para poder ser centralizado no terminal
            " ",
            "1: Cadastrar produtos",                    
            "2: Listar produtos",
            "3: Atualizar produto",
            "4: Excluir produto",
            "5: Pesquisar item",
            "0: Sair",
            " ",
            
        };

        // Largura padrão do terminal
        int larguraTerminal = 80;

        for (String linha : menuItens) {                        
            // Calcula os espaços necessários para centralizar
            int espacos = (larguraTerminal - linha.length()) / 2;   //Calcula quantos espaços em branco são necessários para centralizar o texto   
            String formato = "%" + (espacos + linha.length()) + "s%n";   //Cria uma formataçao do texto centralizado              
            System.out.printf(formato, linha);  //imprime o menu de forma centralizada
        }
        
    }


    public static void continuar(Scanner entrada){
        System.out.println("\nPressione ENTER para voltar ao menu...");
        entrada.nextLine();
    }
    

    public static void listarProdutos(ArrayList<Produto> listaProdutos){

    System.out.println(" ");
    System.out.println("--- LISTA DE PRODUTOS CADASTRADOS ---");
    System.out.println(" ");

    if(listaProdutos.isEmpty()){

        System.out.println("A lista está vazia.");
        System.out.println(" ");

    }else{

        for (int i = 0; i < listaProdutos.size(); i++) {

            Produto p = listaProdutos.get(i);

            System.out.println(
                "Posição [" + i + "] -> " +
                p.getProduto() +
                " | Qtd: " + p.getQuantidade() +
                " | Valor Unit: " + p.getValor() +
                " | Valor Total: " + p.valorTotal()
            );
        }

        System.out.println(" ");
        }
    }





} 
