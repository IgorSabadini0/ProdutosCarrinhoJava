public class Produto {
    private String nome;

    private double preco;

    public Produto(String nomeProduto, double precoProduto) {
        nome = nomeProduto;
        preco = precoProduto;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
