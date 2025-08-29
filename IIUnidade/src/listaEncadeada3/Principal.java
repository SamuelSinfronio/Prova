package listaEncadeada3;

import java.util.Scanner;

import listaEncadeada.Celula;
import listaEncadeada2.Lista;

public class Principal {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		int cont = 0;
		Lista l = new Lista();
		
		Celula a = new Celula(1);
		Celula b= new Celula(2);
		Celula c = new Celula(3);
		Celula d = new Celula(4);
		Celula e = new Celula(5);
		Celula f = new Celula(6);
		
	l.adicionarNoComeco(a);	
	l.adicionarNoComeco(b);	
	l.adicionarNoComeco(c);	
	l.adicionarNoComeco(d);	
	
	l.adicionaPorPosicao(2, e);
	l.removerPorPosicao(2);
	
	l.listarElementos();
}
}