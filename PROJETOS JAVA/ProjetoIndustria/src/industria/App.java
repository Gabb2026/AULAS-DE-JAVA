package industria;

public class App {

	public static void main(String[] args) {
		MaquinaCorte mCorte1 = new MaquinaCorte();
		MaquinaSolda mSolda1 = new MaquinaSolda();
		
       mCorte1.setNome("Cortadora CNC 01");
       mCorte1.setSetor ("Corte");
       mCorte1.setStatus ("Em Operação");
       mCorte1.setTipoCorte("Lazer");
       
       mSolda1.setNome("Soldadora MIG 02");
       mSolda1.setSetor ("Soldagem");
       mSolda1.setStatus ("Disponível");
       mSolda1.setTipoSolda("MIG");
       
       OrdemServico servico1 = new OrdemServico();
       OrdemServico servico2 = new OrdemServico();
       
       servico1.setResponsavel("GABRIEL DOS SANTOS SOARES");
       servico1.setMaquina(mCorte1);
       servico1.exibirResumoOrdem();
       System.out.println("  ");     
  
       servico2.setResponsavel("JOÃO MARIO DOS SANTOS");
       servico2.setMaquina(mSolda1);
       servico2.exibirResumoOrdem();
       
       
	}

}
