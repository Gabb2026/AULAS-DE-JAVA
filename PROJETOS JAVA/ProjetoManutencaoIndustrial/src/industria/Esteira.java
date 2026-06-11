package industria;

public class Esteira extends Maquina {
private double velocidade;

public double getVelocidade() {
	return velocidade;
}

public void setVelocidade(double velocidade) {
	if (velocidade >=0) {
	this.velocidade = velocidade;}
	else {
		System.out.println ("ERRO! A VELOCIDADE NÃO PODE SER NEGATIVA");
		
	}
}
@Override
public void exibirDados() {
	super.exibirDados();
	System.out.println ("VELOCIDADE: "+velocidade);
}
@Override
public void realizarManutencao() {
	System.out.println("");
	System.out.println ("LUBRIFICAÇÃO E AJUSTE D ALINHAMENTO DE ESTEIRA REALIZADOS");
	System.out.println("");
}
}
