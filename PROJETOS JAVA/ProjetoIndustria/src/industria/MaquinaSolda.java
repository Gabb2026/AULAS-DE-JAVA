package industria;

public class MaquinaSolda extends Maquina {
private String tipoSolda;

public String getTipoSolda() {
	return tipoSolda;
}

public void setTipoSolda(String tipoSolda) {
	if (tipoSolda!= null && ! tipoSolda.isBlank()) {
	this.tipoSolda = tipoSolda;
	} else {
		System.out.println ("ERRO! TIPO DE SOLDA NÃO PODE SER VAZIO");
	}
}
public void exibirMaquinaSolda() {
	exibirDadosBasicos();
	System.out.println ("TIPO DE SOLDA: "+tipoSolda);
	
}
}
