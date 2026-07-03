import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Produto> produtos = new ArrayList<>();

        int opcao;

        do {
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Comprar produto");
            System.out.println("4 - Repor estoque");
            System.out.println("5 - Remover produto");
            System.out.println("6 - Sair");
            opcao = scan.nextInt();
            scan.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarProduto(scan, produtos);
                    break;
                case 2:
                    listasProduto(produtos);
                    break;
                case 3:
                    comprarProduto(scan, produtos);
                    break;
                case 4:
                    reporProduto(scan, produtos);
                    break;
                case 5:
                    removerProduto(scan, produtos);
                    break;
                case 6:
                    System.out.println("Até logo!");    
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        } while (opcao != 6);
        
        scan.close();
    }

    public static void comprarProduto(Scanner scan, ArrayList<Produto> produtos) {
         System.out.println("--- COMPRAR PRODUTO ---");

         System.out.println("informe o nome do produto: ");
         String nomeProduto = scan.nextLine();

         System.out.println("informe a quantidade do produto: ");
         int qtdProduto = scan.nextInt();
         scan.nextLine();

        boolean produtoEncontrado = false;


        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                produto.comprar(qtdProduto);
                produtoEncontrado = true;
                break;
            } 
        }
        
        if (!produtoEncontrado) {
            System.out.println("Produto não identificado!");
        }
    }

    public static void reporProduto(Scanner scan, ArrayList<Produto> produtos) {
        System.out.println("--- REPOR PRODUTO ---");

        System.out.println("Informe o nome do produto: ");
        String nomeProduto = scan.nextLine();

        System.out.println("Informe a quantidade do produto: ");
        int qtdProduto = scan.nextInt();
        scan.nextLine();

        boolean temProduto = false;

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                produto.repor(qtdProduto);
                temProduto = true;
                break;
            }
        }

        if (!temProduto) {
            System.out.println("Produto não identificado!");
        }
    }

    public static void removerProduto(Scanner scan, ArrayList<Produto> produtos) {
        System.out.println("--- REMOVER PRODUTO ---");
        System.out.println("Digite o nome do produto que deseja remover: ");
        String nomeProduto = scan.nextLine();

        boolean achou = false;

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                achou = true;

                System.out.println("Tem certeza que deseja remover este produto '" + produto.getNome() + "'? (S/N)");
                String confirmacao = scan.nextLine();

                if (confirmacao.equalsIgnoreCase("S")) {
                    produtos.remove(produto);
                    System.out.println("Produto removido com sucesso!");
                } else {
                    System.out.println("Remoção cancelada.");
                }
                break;
            }
        }
        if (!achou) {
            System.out.println("Produto não encontrado.");
        }
    }
 

    public static void cadastrarProduto(Scanner scan, ArrayList<Produto> produtos) {
        System.out.println("--- CADASTRAR PRODUTO ---");

        System.out.println("Nome: ");
        String nomeProduto = scan.nextLine();

        System.out.println("Preço: ");
        Double precoProduto = scan.nextDouble();

        System.out.println("Quantidade: ");
        int qtdProduto = scan.nextInt();
        scan.nextLine();

        Produto novoProdutos = new Produto(nomeProduto, precoProduto, qtdProduto);

        for (Produto produto : produtos) {
            if (produto.getNome().equalsIgnoreCase(nomeProduto)) {
                System.out.println("Esse produto já está cadastrado");
                return;
            }
        }

        produtos.add(novoProdutos);
        System.out.println("Produto cadastrado com sucesso!");
    }

    public static void listasProduto(ArrayList<Produto> produtos) {
        System.out.println("--- Lista de Produtos ---");

        int totalItensEstoque = 0;
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {

            for (Produto produto : produtos) {
                produto.listarProduto();

                totalItensEstoque += produto.getQuantidade();
            }
        }

        System.out.println("--------------------");
        System.out.println("Quantidade de produtos cadastrados: " + produtos.size());
        System.out.println("Total de itens em estoque: " + totalItensEstoque);
    }
}
