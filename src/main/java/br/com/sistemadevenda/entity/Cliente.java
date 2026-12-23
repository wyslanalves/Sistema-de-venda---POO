package br.com.sistemadevenda.entity;

public class Cliente {
	
	private String nome;

	public Cliente(String nome) {
		setNome(nome);
	}

	public void setNome(String nome) {
		if(nome == null || nome.isBlank()) {
			System.out.println("Informe o nome do cliente");
		}
		this.nome = nome;
	}
		
}
