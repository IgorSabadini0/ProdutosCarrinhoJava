public class CarrinhoDeCompras {
    public Produto produto1;

    public Produto produto2;

    public double total = 0.0;

    public double exibirTotal() {
        return total;
    }

    public void adicionarProduto(Produto p) { // p é a variável do novo produto e Produto é o tipo;
        if (produto1 == null) { // Se o produto1 não tiver sido cadastrado ainda;
            produto1 = p;
            total += p.getPreco();
            System.out.println(p.getNome() + " adicionado ao carrinho.");
            return;
        }
        if (produto2 == null) {
            produto2 = p;
            total += p.getPreco();
            System.out.println(p.getNome() + " adicionado ao carrinho");
            return;
        }
        System.out.println("Carrinho cheio! Só cabem 2 produtos.");
    }
}
