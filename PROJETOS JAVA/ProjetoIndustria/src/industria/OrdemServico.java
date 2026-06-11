package industria;

public class OrdemServico {
private String responsavel;
private Maquina maquina;
public String getResponsavel() {
	return responsavel;
}
public void setResponsavel(String responsavel) {
	if (responsavel != null && ! responsavel.isBlank()) {
	this.responsavel = responsavel;
	} else {
		System.out.println ("RESPONSAVEL NÃO PODE SER VAZIO");
	}
}
public Maquina getMaquina() {
	return maquina;
}
public void setMaquina(Maquina maquina) {
	if (maquina != null) {
	this.maquina = maquina;
	} else {
		System.out.println ("MAQUINA NÃO PODE SER NULO");
	}
} 
public void exibirResumoOrdem() {
	System.out.println ("RESPONSÁVEL: " +responsavel);
	if (maquina instanceof MaquinaCorte) {
		MaquinaCorte maquinaCorte = (MaquinaCorte) maquina;
		maquinaCorte.exibirMaquinaCorte();
	
	}  else if (maquina instanceof MaquinaSolda) {
		MaquinaSolda maquinaSolda = (MaquinaSolda) maquina;
		maquinaSolda.exibirMaquinaSolda();
	}
}
}
