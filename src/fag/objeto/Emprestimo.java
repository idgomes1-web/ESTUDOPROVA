package fag.objeto;

import java.time.LocalDate;

public class Emprestimo {
	
	private Leitor leitor;
	private Item item;
	private LocalDate dataEmprestimo;
	private int dias;
	private boolean devolvido;
	
	public Emprestimo (Leitor leitor, Item item, LocalDate dataEmprestimo, int dias, boolean devolvido) {
		setLeitor(leitor);
		setItem(item);
		setDataEmprestimo(dataEmprestimo);
		setDias(dias);
		this.devolvido = devolvido;
	}
	
	
	//getters
	public Leitor getLeitor() {
		return leitor;
	}
	
	public Item getItem() {
		return item;
	}
	
	public LocalDate getDataEmprestimo() {
		return dataEmprestimo;
	}
	
	public int getDias() {
		return dias;
	}
	
	
	//steers
	public void setLeitor(Leitor leitor) {
		this.leitor = leitor;
	}
	
	public void setItem(Item item) {
		this.item = item;
	}
	
	public void setDataEmprestimo(LocalDate dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}
	
	public void setDias(int dias) {
		this.dias = dias;
	}
	
	
	public boolean isDevolvido() {
		return devolvido;
	}
	
	public void alterarDevolvido() {
		devolvido = !devolvido;
	}
	
	
	//metodos
	
	public void exibirInfo() {
		System.out.println("\nData do emprestimo: " + dataEmprestimo);
		item.apresentarse();
		System.out.println("\nLeitor: " + leitor.getNome());
		System.out.println("Data prevista de entrega: " + dataEmprestimo.plusDays(dias));
		System.out.println("Devolvido: " + devolvido);
	}
	
	
	
}
