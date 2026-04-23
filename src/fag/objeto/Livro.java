package fag.objeto;

public class Livro extends Item {
	
	private String autor;
	
	public Livro(String titulo, String dataPubli, String autor) {
		super(titulo, dataPubli);
		setAutor(autor);
	}
 
	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	
	@Override
	public void apresentarse() {
		super.apresentarse();
		System.out.println("Autor do livro: " + autor);
	}

}
