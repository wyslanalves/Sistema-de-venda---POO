package br.com.sistemadevenda;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import br.com.sistemadevenda.entity.Cliente;
import br.com.sistemadevenda.entity.Pedido;
import br.com.sistemadevenda.entity.Produto;

public class Main {

    public static void main(String[] args) {
    	
        Scanner scanner = new Scanner(System.in);

        System.out.println("Informe o nome do cliente");
        Cliente cliente = new Cliente(scanner.nextLine());
        
        List<Produto> produtos = new ArrayList<>();
        String continuar = "S";
        
        while (continuar.equalsIgnoreCase("S")) {
        	System.out.println("Nome do produto: ");
        	String nome = scanner.nextLine();
        	
        	System.out.println("Quantidade: ");
        	int quantidade = Integer.parseInt(scanner.nextLine().trim());
        	
        	System.out.println("Valor: ");
        	BigDecimal valor = new BigDecimal(scanner.nextLine().trim().replace(",", "."));
        	
        	produtos.add(new Produto(nome, quantidade, valor));
        	
        	System.out.println("Adicionar outro produto? (S/N): ");
        	continuar = scanner.nextLine().trim();
        }
        
        Pedido pedido = new Pedido(cliente, produtos);
        System.out.println("Total: R$ " + pedido.total());
    
    	scanner.close();
    }
}