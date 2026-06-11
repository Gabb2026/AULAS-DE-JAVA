package industria;

public class Maquina {
private String nome;
private String setor;
private String status;
public String getNome() {
	return nome;
}
public void setNome(String nome) {
	if (nome != null && ! nome.isBlank()){
	this.nome = nome;
	} else {
		System.out.println("ERRO! O NOME NÃO PODE SER VAZIO");
	}
}
public String getSetor() {
	return setor;
}
public void setSetor(String setor) {
	if (setor != null && ! setor.isBlank()) {
	this.setor = setor;
	} else {
		System.out.println("ERRO! O SETOR NÃO PODE SER VAZIO");
	}
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	if (status != null && ! status.isBlank() ) {
	this.status = status;
	} else {
		System.out.println("ERRO! STATUS NÃO PODE SER VAZIO");
	}
}
public void exibirDadosBasicos() {
	System.out.println ("MAQUINA: " + nome);
	System.out.println ("SETOR: " + setor);
	System.out.println ("STATUS: " + status);
	
}
}
