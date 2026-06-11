package comercio;

public class App {

	public static void main(String[] args) {
		Produto produto1 = new Produto("BALA", 1.50);
		Produto produto2 = new Produto("AÇAÍ", 18.50, 15);
		Produto produto3 = new Produto();
		produto1.exibirProduto();
		System.out.println(" ");
		produto2.exibirProduto();
		System.out.println(" ");
		produto3.exibirProduto();
	}

}
