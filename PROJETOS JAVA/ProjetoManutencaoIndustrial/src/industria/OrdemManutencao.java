package industria;

public class OrdemManutencao {
private String numero;
private String descricao;
private Maquina maquina;
private Tecnico tecnico;
public String getNumero() {
	return numero;
}
public void setNumero(String numero) {
	if (numero!=null&&!numero.isBlank()) {
	this.numero = numero;}
	else {
		System.out.println("ERROR! NUMERO INVALIDO");
	}
	}

public String getDescricao() {
	
	return descricao;
		
}
public void setDescricao(String descricao) {
	if (descricao!=null&&!descricao.isBlank()) {
	this.descricao = descricao;}
	else {
        System.out.println("ERRO! DECRIÇÃO VAZIA");
        }		
}
public Maquina getMaquina() {
	return maquina;
}
public void setMaquina(Maquina maquina) {
	this.maquina = maquina;
}
public Tecnico getTecnico() {
	return tecnico;
}
public void setTecnico(Tecnico tecnico) {
	if (tecnico!=null) {
	this.tecnico = tecnico;}
}
public void exibirOrdem() {
	System.out.println ("NUMERO DA ORDEM: " +numero);
	System.out.println("DESCRIÇÃO DA ORDEM: " +descricao);
	System.out.println("MAQUINA: "+ maquina.getNome());
	System.out.println("TECNICO: "+tecnico.getNome());
	System.out.println("ESPECIALIDADE DO TECNICO: "+tecnico.getEspecialidade());
	System.out.println("STATUS DA MAQUINA: "+maquina.getStatus());
	
	
}
}
