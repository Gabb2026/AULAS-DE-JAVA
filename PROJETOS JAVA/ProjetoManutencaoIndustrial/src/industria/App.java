package industria;

public class App {

	public static void main(String[] args) {
		Esteira esteira1 = new Esteira();
		RoboSolda robo1 = new RoboSolda();
		Tecnico tecnico1 = new Tecnico();
		OrdemManutencao ordem1 = new OrdemManutencao();
		OrdemManutencao ordem2 = new OrdemManutencao();
		Empacotadora empacotadora1 = new Empacotadora();
		
		esteira1.setNome("ESTEIRA");
		esteira1.setStatus("OPERANDO");
		esteira1.setCodigo("4512");
		esteira1.setVelocidade(15.50);
		esteira1.exibirDados();
		esteira1.realizarManutencao();
		
		robo1.setNome("ROBO DE SOLDA");
		robo1.setStatus("PARADO");
		robo1.setCodigo("2512");
		robo1.setQuantidadeEixos(5);
		esteira1.exibirDados();
		esteira1.realizarManutencao();
		
		tecnico1.setNome("GABRIEL");
		tecnico1.setEspecialidade("SOLDA");
		tecnico1.setMatricula("7845");
		
		ordem1.setNumero("9865");
		ordem1.setDescricao("Manutenção do Robo de Solda");
		ordem1.setMaquina(robo1);
		ordem1.setTecnico(tecnico1);
		ordem1.exibirOrdem();
		
		ordem1.setNumero("8574");
		ordem1.setDescricao("Manutenção esteira");
		ordem1.setMaquina(esteira1);
		ordem1.setTecnico(tecnico1);
		ordem1.exibirOrdem();
		
		empacotadora1.setNome("EMPACOTADORA");
		empacotadora1.setStatus("OPERANDO");
		empacotadora1.setCodigo("2513");
		empacotadora1.setVelocidadeEmpacotamento(15);
		empacotadora1.exibirDados();
		empacotadora1.realizarManutencao();
		
		

	}

}
