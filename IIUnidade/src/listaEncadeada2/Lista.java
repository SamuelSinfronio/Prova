package listaEncadeada2;

import listaEncadeada.Celula;

public class Lista {

// as referencias são: o primeiro e o último da lista.

	private Celula cabeca; 
	private Celula cauda; 
	
	private int totalElementos = 0; 
	
	public void adicionarNoComeco(Object elemento) {
		
	Celula celula = new Celula(this.cabeca,elemento);
	
	this.cabeca = celula;
	if(this.totalElementos == 0) {
		this.cauda = celula;
	}
	
	this.totalElementos++;
	}
	
	public void adicionaNoFinal(Object elemento) {
		
	if(this.totalElementos==0) {
		
	adicionarNoComeco(elemento);
	
	}
	else {
	Celula celula = new Celula(elemento);
	this.cauda.setProximo(celula);
	this.cauda = celula;
	this.totalElementos++;
	}
	
	
}
	
	public void listarElementos() {
		
	Celula atual = this.cabeca;
	for(int cont = 0;cont<this.totalElementos-1;cont++) {
	
		System.out.println(atual.getElemento()+"-");
		atual =atual.getProximo();
	}
		
	System.out.println(atual.getElemento()+"]");
		
	}
	
	public void adicionaPorPosicao(int posicao, Object elemento) {
	
	    if (posicao == 0) {
	        this.adicionarNoComeco(elemento);
	        return;
	    }


	    if (posicao == this.totalElementos) {
	        this.adicionaNoFinal(elemento);
	        return;
	    }


	    if (posicao < 0 || posicao > this.totalElementos) {
	        throw new IllegalArgumentException("Posição inválida.");
	    }

	
	    Celula anterior = this.cabeca;
	    for (int i = 0; i < posicao - 1; i++) {
	        anterior = anterior.getProximo();
	    }


	    Celula novaCelula = new Celula(anterior.getProximo(), elemento);
	    anterior.setProximo(novaCelula);
	    
	 
	    this.totalElementos++;
}
	
	public Object removerPorPosicao(int posicao) {
	   
	    if (posicao < 0 || posicao >= this.totalElementos) {
	        throw new IllegalArgumentException("Posição inválida.");
	    }

	    if (posicao == 0) {
	        Object elementoRemovido = this.cabeca.getElemento();
	        this.cabeca = this.cabeca.getProximo();
	        this.totalElementos--;
	        
	      
	        if (this.totalElementos == 0) {
	            this.cauda = null;
	        }
	        return elementoRemovido;
	    }
	    
	    Celula anterior = this.cabeca;
	    for (int i = 0; i < posicao - 1; i++) {
	        anterior = anterior.getProximo();
	    }
	   
	    Celula aRemover = anterior.getProximo();
	    
	    anterior.setProximo(aRemover.getProximo());
	    
	    if (posicao == this.totalElementos - 1) {
	        this.cauda = anterior;
	    }

	    this.totalElementos--;
	    return aRemover.getElemento();
}
	
}