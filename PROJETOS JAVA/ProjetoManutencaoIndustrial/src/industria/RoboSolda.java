package industria;

public class RoboSolda extends Maquina {
private int quantidadeEixos;

public int getQuantidadeEixos() {
	return quantidadeEixos;
}

public void setQuantidadeEixos(int quantidadeEixos) {
	if (quantidadeEixos > 0) {
	this.quantidadeEixos = quantidadeEixos;}
	else {
		System.out.println("ERRO! QUANTIDADE DE EIXOS DEVERÁ SER MAIOR QUE ZERO");
	}
}
@Override
public void exibirDados() {
	super.exibirDados();
	System.out.println ("QUANTIDADE DE EIXOS: "+quantidadeEixos);
}
@Override
public void realizarManutencao() {
	System.out.println ("CALIBRAÇÃO DOS EIXOS E VERIFICAÇÃO DO SISTEA DE SOLDA REALIZADAS");
}
}
