package edu;

public class Paciente {

String nome;
int rg;
int idade;

@Override
public String toString() {
	return "Paciente [nome=" + nome + ", rg=" + rg + ", idade=" + idade + "]";
}
public Paciente() {
	super();
}
public Paciente(String nome, int rg, int idade) {
	super();
	this.nome = nome;
	this.rg = rg;
	this.idade = idade;
}
public String getNome() {
	return nome;
}
public void setNome(String nome) {
	this.nome = nome;
}
public double getRg() {
	return rg;
}
public void setRg(int rg) {
	this.rg = rg;
}
public int getIdade() {
	return idade;
}
public void setIdade(int idade) {
	this.idade = idade;
}

	
	
}
