package comercio;

public class Produto {
private String nome;
private int estoque;
private double preco;

public Produto() {
	nome = "Produto Padrão";
	estoque = 0;
	preco = 0.0;
}
public Produto (String nome, double preco) {
	this.nome = nome;
	this.preco = preco;
	estoque = 0;
}
public Produto (String nome, double preco, int estoque) {
	this.nome = nome;
	this.preco = preco;
	this.estoque = estoque;
}

public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome = nome;
}
public int getEstoque() {
	return estoque;
}
public void setEstoque(int estoque) {
	this.estoque = estoque;
}
public double getPreco() {
	return preco;
}
public void setPreco(double preco) {
	this.preco = preco;
	
}
public void exibirProduto() {
	System.out.println ("NOME: " +nome);
	System.out.println ("PREÇO: " +preco);
	System.out.println ("ESTOQUE: " +estoque);
}
}
