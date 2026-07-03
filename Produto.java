public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, Double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void listarProduto() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Preço: R$" + this.preco);
        if (this.quantidade == 0) {
            System.out.println("Produto sem estoque.");
        } else {
        System.out.println("Quantidade: " + this.quantidade);
        }
    }

    public void comprar(int qtd) {
        if (qtd <= this.quantidade) {
        double clrCompra = this.preco * qtd;
        this.quantidade -= qtd;
        } else {
            System.out.println("Estoque insuficiente. ");
        }
    }

    public void repor(int qtd) {
        this.quantidade += qtd;
    }

    public String getNome() {
        return this.nome;
    }

    public Double getPreco() {
        return this.preco;
    }

    public int getQuantidade() {
        return this.quantidade;
    }

     
} 
