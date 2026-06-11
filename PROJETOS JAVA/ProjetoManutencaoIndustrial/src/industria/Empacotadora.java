package industria;

public class Empacotadora extends Maquina {
	private int velocidadeEmpacotamento;

	public int getVelocidadeEmpacotamento() {
		return velocidadeEmpacotamento;
	}

	public void setVelocidadeEmpacotamento(int velocidadeEpacotamento) {
		if (velocidadeEmpacotamento >= 0) {
		this.velocidadeEmpacotamento = velocidadeEpacotamento;}
		else {
			System.out.println ("ERRO! VELOCIDADE NÃO PODE SER INFERIOR A 0");
		}
	}

	@Override
	public void exibirDados() {
		super.exibirDados();
		System.out.println ("VELOCIDADE: "+velocidadeEmpacotamento);
	}	
    
	@Override
	public void realizarManutencao() {
		System.out.println("");
		System.out.println ("LIMPEZA DA MAQUINA REALIZADA");
		System.out.println("");
	}

}
