package fag.objeto;

public class Revista extends Item {
	
	private int numEdicao;
	
	public Revista(String titulo, String dataPubli, int numEdicao) {
		super(titulo, dataPubli);
		setNumEdicao(numEdicao);
	}
	
	

	public int getNumEdicao() {
		return numEdicao;
	}

	public void setNumEdicao(int numEdicao) {
		this.numEdicao = numEdicao;
	}
	
	
	@Override
	public void apresentarse() {
		super.apresentarse();
		System.out.println("Numero da edicao: " + numEdicao);
	}


}
