package command;

public class Endereco {
	private String logradouro;

	public String getLogradouro() {
		return logradouro;
	}

	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}

	@Override
	public String toString() {
		return "endereço=" + logradouro;
	}
}