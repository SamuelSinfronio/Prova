package edu;

import java.util.Arrays;

public class Principal {

public static void main(String[] args) {
	
	Paciente a = new Paciente("Pedro", 799987898, 34);
	Paciente b = new Paciente("João", 799923898, 54);
	Paciente d = new Paciente("Tiago", 729997898, 24);
	Paciente e = new Paciente("Paulo", 723987598, 90);
	Paciente f = new Paciente("Estevão", 799987898, 84);
	Paciente g = new Paciente("Lucas", 793534598, 24);
	Paciente h = new Paciente("Mateus", 794646598, 74);
	
	ColecaoPaciente c = new ColecaoPaciente();
	
	//Professor, aqui estão os pacientes cadastrados.
	c.cadastrarPaciente(a);
	c.cadastrarPaciente(b);
	c.cadastrarPaciente(d);
	c.cadastrarPaciente(e);
	c.cadastrarPaciente(f);
	c.cadastrarPaciente(g);
	
	
	//Professor, aqui o senhor vê a quantidade de pacientes.
	System.out.println("A quantidade de pacientes é: " + c.quantidade());
	
	//Professor, aqui o senhor vê a quantidade total de pacientes listados. 
	c.listarPacientes();
	
	//Professor, eu fiz, mas não consegui encontrar o erro, espero que considere.
	c.cadastrarPorPosicao(2, h);
	
	//Professor, aqui o senhor busca o paciente pelo nome.
	System.out.println(c.procurarPacienteNome("Lucas"));
	
	
	
	
}
	
	
}
