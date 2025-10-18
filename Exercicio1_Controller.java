package controller;

import herculano.Lista;

public class Exercicio1_Controller {
	
	Lista[] lista;
	

	public Exercicio1_Controller() {
		lista = new Lista[50];
	}
	
	public int hash(int num) {
		int posicao = num % 5;
		return posicao;
	}
	
	public void inicializarLista() {
		int tamanho = lista.length;
		for (int i = 0; i < tamanho; i++) {
			lista[i] = new Lista();
		}
	}
	
	public void adicionarValor(int posicao, int num) {
		lista[posicao].addFirst(num);
	}

}

