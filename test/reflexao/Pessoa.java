package reflexao;

import java.util.Date;

public class Pessoa {
	private final String nome;
	private Mes mesParaFerias;
	private Date agendamento;
	private Double valor;

	public Pessoa(String nome) {
		this.nome = nome;
		System.out.println("Pessoa(" + nome + ")");
	}

	public Pessoa() {
		this(null);
	}

	public String getNome() {
		return nome;
	}

	public Mes getMesParaFerias() {
		return mesParaFerias;
	}

	public void setMesParaFerias(Mes mesParaFerias) {
		this.mesParaFerias = mesParaFerias;
	}

	public Date getAgendamento() {
		return agendamento;
	}

	public void setAgendamento(Date agendamento) {
		this.agendamento = agendamento;
		System.out.println("Agendamento para:" + this.agendamento);
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
		System.out.println("Valor:" + this.valor);
	}

	public void agendamentoValor(Date date, Double valor) {
		System.out.println("Agendamento e Valor");
		setAgendamento(date);
		setValor(valor);
	}

	@Override
	public String toString() {
		return nome + " tira férias em " + mesParaFerias;
	}
}