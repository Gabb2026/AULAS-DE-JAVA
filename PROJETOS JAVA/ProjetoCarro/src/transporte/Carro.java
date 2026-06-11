package transporte;

public class Carro {
private String modelo;
private int ano;

public Carro() {
	modelo = "Não Informado";
	ano = 0;
}
public Carro(String modelo, int ano) {
	this.modelo = modelo;
	this.ano = ano;
}
public void exibirCarro() {
	System.out.println ("MODELO: " +modelo);
	System.out.println ("Ano: " + ano);
}
}
