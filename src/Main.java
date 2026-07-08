public class Main {
    public static void main(String[] args) {
        Produto produtoA = new Produto("Teclado Mecânico", 150.00);
        Produto produtoB = new Produto("Mouse gamer", 80.00);
        Produto produtoC = new Produto("Fone de ouvido", 120.00);

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

        System.out.println(carrinho.exibirTotal());

        carrinho.adicionarProduto(produtoA);
        carrinho.adicionarProduto(produtoB);

    System.out.println(carrinho.exibirTotal());

        carrinho.adicionarProduto(produtoC);
    }
}