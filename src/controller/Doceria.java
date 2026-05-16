package controller;

import br.elinos.ListaGenerica.Lista;
import model.Chocolate;

public class Doceria {

	Lista[] tabelaHashChocolate;
	
	public Doceria() {
		super();
		tabelaHashChocolate = new Lista[5];
		inicializarTabelaHash();
	}

	private void inicializarTabelaHash() {
		int tamanho = tabelaHashChocolate.length;
		for (int i = 0; i < tamanho; i++) {
			tabelaHashChocolate[i] = new Lista();
		}
	}
}
