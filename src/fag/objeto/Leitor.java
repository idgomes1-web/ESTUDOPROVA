package fag.objeto;

public class Leitor {
	
	private String nome;
	private String cpf;
	private String email;
	
	public Leitor(String nome, String cpf, String email) {
		setNome(nome);
		setCpf(cpf);
		setEmail(email);
	}
	
	//getters
	public String getNome() {
		return nome;
	}
	
	public String getCpf() {
		return cpf;
	}
	
	public String getEmail() {
		return email;
	}
	
	//setters
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setCpf(String cpf) {
		this.cpf = cpf;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	
	

}
