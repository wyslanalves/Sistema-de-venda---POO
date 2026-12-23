package br.com.sistemadevenda.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
	
	private Cliente cliente;
	private List<Produto> produtos = new ArrayList<>();
	
	public Pedido(Cliente cliente, List<Produto> produtos) {
		this.cliente = cliente;
		this.produtos = produtos;
	}
	
	public BigDecimal total() {
		BigDecimal total = BigDecimal.ZERO;
		
		for (Produto produto: produtos) {
			total = total.add(produto.subtotal());
		}
		
		return total;
	}

}
