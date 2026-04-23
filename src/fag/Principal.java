package fag;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.objeto.Biblioteca;
import fag.objeto.Emprestimo;
import fag.objeto.Item;
import fag.objeto.Leitor;
import fag.objeto.Livro;
import fag.objeto.Revista;

public class Principal {
	static List<Leitor> leitores = new ArrayList<>();
	static List<Item> itens = new ArrayList<>();
	
	static Biblioteca biblioteca = new Biblioteca();
	
	public static Scanner scan = new Scanner(System.in);
	
	public static void main(String[] args) {
		criarDemonstracao();

		mostrarMenu();
		
	}

	private static void mostrarMenu() {
		int escolha=0;
		
		System.out.println("------ BEM VINDO A BIBLIOTECA ------\n");
			
		do {
			System.out.println("\n---- MENU ----\n");
			System.out.println("1 - Cadastrar leitor");
			System.out.println("2 - Cadastrar item");
			System.out.println("3 - Cadastrar emprestimo");
			System.out.println("4 - Listar emprestimos pendentes");
			System.out.println("5 - Realizar devolucao");
			System.out.println("6 - Listar todos os emprestimos");
			System.out.println("0 - Sair");
			System.out.println("\nDigite sua escolha: ");
			escolha = scan.nextInt();
			scan.nextLine();
			
			validarEscolha(escolha);
		}while(escolha != 0);
		
	}

	private static void validarEscolha(int escolha) {
		switch(escolha) {
		case 1:
			cadastrarLeitor();
		break;
		case 2:
			cadastrarItem();
		break;
		case 3:
			cadastrarEmprestimo();
		break;
		case 4:
			listarPendencias();
		break;
		case 5:
			realizarDevolucao();
		break;
		case 6:
			biblioteca.listarEmprestimos();
		break;
		case 0:
			System.out.println("\nSAINDO DA BIBLIOTECA...");
			System.out.println("SISTEMA ENCERRADO!!!");
		break;
		default:
			System.out.println("\nFACA UMA ESCOLHA VALIDA!!!");
		break;
		}
	}

	private static void realizarDevolucao() {
		System.out.println("\nEmprestimos pendentes\n");
		biblioteca.listarPendentes();
		
		System.out.println("\nEscolha o indice:");
		int escolha = scan.nextInt();
		scan.nextLine();
		
		biblioteca.realizarDevolucao(escolha);
	}

	private static void listarPendencias() {
		biblioteca.listarPendentes();
	}

	private static void cadastrarEmprestimo() {
		//selecionar leitor
		
		for(int i=0; i<leitores.size();i++) {
			System.out.println((i+1) + " - " + leitores.get(i).getNome());
		}
		System.out.println("\nEscolha o leitor para o cadastro: ");
		int leitor = scan.nextInt();
		scan.nextLine();
		
		//selecionar irem
		
		for(int i=0; i<itens.size(); i++) {
			System.out.println((i+1) + " - " + itens.get(i).getTitulo());
		}
		System.out.println("\nDigite o item que quer cadastar: ");
		int item = scan.nextInt();
		scan.nextLine();
		
		//dias
		System.out.println("\nDigite os dias de emprestimo: ");
		int dias = scan.nextInt();
		scan.nextLine();
		
		Emprestimo e = new Emprestimo(leitores.get(leitor-1), 
				itens.get(item-1), 
				LocalDate.now(), 
				dias, 
				false);
		
		biblioteca.adicionarEmprestimo(e);
		System.out.println("\n Emprestimo cadastrado com sucesso");
		
	}

	private static void cadastrarItem() {
		System.out.println("\n 1 - Livro");
		System.out.println("2 - Revista");
		int selecao = scan.nextInt();
		scan.nextLine();
		
		System.out.println("\nDigite o titulo: ");
		String titulo = scan.nextLine();
		
		System.out.println("Digite o ano de publicacao ");
		String data = scan.nextLine();
		
		Item item = null;
		
		if(selecao == 1) {
			System.out.println("DIgite o nome do autor: ");
			String nome = scan.nextLine();
			item = new Livro(titulo, data, nome);
		}else if(selecao == 2) {
			System.out.println("Digite o numero da edicao: ");
			int edicao = scan.nextInt();
			scan.nextLine();
			item = new Revista(titulo, data, edicao);
		}else {
			System.out.println("Digite uma opcao valida!");
		}
		
		itens.add(item);
		System.out.println("\nItem cadastrsado com suceso");
	}

	private static void cadastrarLeitor() {
		System.out.println("\nInsira o nome: ");
		String nome = scan.nextLine();
		
		System.out.println("\nInsira o CPF: ");
		String cpf = scan.nextLine();
		
		System.out.println("\nInsira o email: ");
		String email = scan.nextLine();
		
		Leitor leitor = new Leitor(nome, cpf, email);
		leitores.add(leitor);
		System.out.println("\nLeitor cadastrado com sucesso!");
	}

	private static void criarDemonstracao() {
		
		//itens
		Livro l = new Livro("Orgulho e preconceito", "1800", "jane Austen");
		Revista r = new Revista("capricho", "2010", 8);

		
		//leitores
		Leitor l1 = new Leitor("Isabel", "111.333.444-00", "isa@gmails");
		Leitor l2 = new Leitor("jonas", "222.666.777-99", "jonaa@gmails");
		
		itens.add(l);
		itens.add(r);
		
		leitores.add(l1);
		leitores.add(l2);
		
		
		//emprestimos
		
		Emprestimo e1 = new Emprestimo(l1, l, LocalDate.now(), 7, false);
		Emprestimo e2 = new Emprestimo(l2, r, LocalDate.now(), 5, true);
		
		biblioteca.adicionarEmprestimo(e1);
	    biblioteca.adicionarEmprestimo(e2);
	}

	

}
