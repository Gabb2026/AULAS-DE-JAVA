package industria;

public class Maquina {
private String nome;
private String status;
private String codigo;
public String getNome() {
	return nome;
}
public void setNome(String nome) {
	if (nome!= null && !nome.isBlank()) {
	this.nome = nome;}
	else {
		System.out.println ("ERRO! NOME NÃO PODE SER VAZIO");
	}
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	if (status != null &&
	status.equals("OPERANDO")||
	status.equals("PARADO")||
	status.equals("EM MANUTENÇÃO")){
	this.status = status;}
	else {
		System.out.println ("ERRO! STATUS INSERIDO NÃO VALIDO");
	}
}
public String getCodigo() {
	return codigo;
}
public void setCodigo(String codigo) {
	if (codigo != null && !codigo.isBlank()) {
	this.codigo = codigo;}
else {
	System.out.println("ERRO! CODIGO INVALIDO");
}
}
public void exibirDados() {
	System.out.println ("NOME: " +nome);
	System.out.println ("STATUS: " +status);
	System.out.println ("CODIGO: " +codigo);
}
public void realizarManutencao() {
	System.out.println("");
	System.out.println("MANUTENÇÃO GERAL DA MAQUINA REALIZADA");
	System.out.println("");
}

}
