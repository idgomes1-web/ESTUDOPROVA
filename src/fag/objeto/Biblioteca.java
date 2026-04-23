package fag.objeto;

public class Biblioteca {
	
	public Emprestimo[] emprestimos = new Emprestimo[10];
	private int contador = 0;
	
	
	public void adicionarEmprestimo(Emprestimo e) {
		if(contador<10) {
			emprestimos[contador] = e;
			contador++;
		}else {
			System.out.println("\nNao ha espaco disponivel");
		}
	}
	
	public void listarPendentes() {
		for(int i=0; i<contador;i++) {
			if(!emprestimos[i].isDevolvido()) {
				 System.out.println(i + " - ");
				emprestimos[i].exibirInfo();
				System.out.println("-----");
			}
			
		}
		
	}
	
	public void realizarDevolucao(int escolha) {
		if(escolha>0 && escolha<emprestimos.length) {
			Emprestimo e = emprestimos[escolha];
			e.alterarDevolvido();
			System.out.println("\nDevolucao concluida!");
		}else {
			System.out.println("\nEscolha invalida!");
		}
	}
	
	public void listarEmprestimos() {
	    for (int i = 0; i < contador; i++) {
	        Emprestimo e = emprestimos[i];

	        e.exibirInfo();
	        System.out.println("------\n");
	    }
	}
	
	
	
	

}
