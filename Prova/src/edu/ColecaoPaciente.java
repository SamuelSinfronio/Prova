package edu;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ColecaoPaciente {

Paciente[] pacientes = new Paciente[5];
int totalPaciente = 0;

private void aumentarArray() {
	
	if(this.totalPaciente==this.pacientes.length) {
	
	Paciente[] novoPaciente = new Paciente[this.pacientes.length*2];
	System.arraycopy(this.pacientes, 0, novoPaciente, 0, this.pacientes.length);
	this.pacientes = novoPaciente;
	
	}
	
	
}

public void listarPacientes() {
	
	System.out.println(Arrays.toString(this.pacientes));
	
}



	
public void cadastrarPaciente(Paciente c) {
	
	aumentarArray();
	this.pacientes[this.totalPaciente] = c;
	this.totalPaciente++;
	
	
	
}

public int quantidade() {
	
	
return this.totalPaciente;
	
}

public boolean verificarPorPosicao(int posicao) {
	
	return posicao>=0 && posicao<=this.totalPaciente;
	
	
	
}

public void cadastrarPorPosicao (int posicao, Paciente s) {
	
	if(!verificarPorPosicao(posicao)) {
		
		throw new IllegalArgumentException("Essa poçao não pode ser usada");
		
	}
	
	aumentarArray();
	
	for(int conta = this.totalPaciente-1; conta>=posicao;conta--) {
		
		this.pacientes[conta+1]=this.pacientes[conta];
		
	}
	
	this.pacientes[posicao] = s;
	this.totalPaciente++;
}



public Paciente procurarPacienteNome(String f) {
	
	Paciente s = null;
	
	for(int conta = 0; conta<this.totalPaciente; conta++) {
		
		if(this.pacientes[conta].getNome().equals(f)) {
			
			s = pacientes[conta];
			
		}
	}
	
	return s;
	
}

public Paciente procurarPacientePosicao(int posicao) {
	
	Paciente s = null;
	
	for(int conta = 0; conta<this.totalPaciente; conta++) {
		
		if(this.pacientes[conta].getNome().equals(posicao)) {
			
			s = pacientes[conta];
			
			
		}
	}
	
	return s;
	
}

}
