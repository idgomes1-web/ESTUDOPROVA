package fag.objeto;
import fag.objeto.Leitor;


public class Item {
	
	private String titulo;
	private String dataPubli;
	//private Leitor leitor;
	//private boolean status;
	
	public Item(String titulo, String dataPubli) {
		setTitulo(titulo);
		setDataPubli(dataPubli);
		//setLeitor(leitor);
	}
	
	
	//getters
	public String getTitulo() {
		return titulo;
	}
	
	public String getDataPubli() {
		return dataPubli;
	}
	
	/*public Leitor getLeitor() {
		return leitor;
	}*/
	
	//setters
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public void setDataPubli(String dataPubli) {
		this.dataPubli = dataPubli;
	}
	
	/*public void setLeitor(Leitor leitor) {
		this.leitor = leitor;
	}*/
	
	//metodod
	public void apresentarse() {
		System.out.println("\nTitulo: " + titulo);
		System.out.println("Data de publicacao: " + dataPubli);
	}
	
	/*public boolean isStatus() {
		return status;
	}
	
	public void alterarStatus() {
		status = !status;
	}*/

}
