package industria;

public class MaquinaCorte extends Maquina {
private String tipoCorte;

public String getTipoCorte() {
	return tipoCorte;
}

public void setTipoCorte(String tipoCorte) {
	if (tipoCorte != null && ! tipoCorte.isBlank()) {
	this.tipoCorte = tipoCorte;
	} else {
		System.out.println ("ERRO! TIPO DE CORTE NÃO PODE SER VAZIO");
	}
}
public void exibirMaquinaCorte() {
	exibirDadosBasicos();
	System.out.println ("TIPO DE CORTE: " + tipoCorte);
	
}
}
