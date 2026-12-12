package command;

import org.junit.Test;

import br.com.persist.assistencia.CommandUtil;

public class CommandUtilTest {
	@Test
	public void processarStringNull() {
		CommandUtil util = new CommandUtil();
		util.processar(null);
	}

	@Test
	public void processarStringInvalida() {
		CommandUtil util = new CommandUtil();
		util.processar("teste");
	}

	@Test
	public void processarCommandIncompleto() {
		CommandUtil util = new CommandUtil();
		util.processar("<cmd");
	}

	@Test
	public void processarCommandIncompleto2() {
		CommandUtil util = new CommandUtil();
		util.processar("<cmd ");
	}

	@Test
	public void processarLog() {
		CommandUtil util = new CommandUtil();
		util.processar("<cmdLog command={log}");
	}

	@Test
	public void parseDateInvalido() {
		CommandUtil util = new CommandUtil();
		util.processar("<cmdParseDate ");
	}

	@Test
	public void parseDateInvalido2() {
		CommandUtil util = new CommandUtil();
		util.processar("<cmdParseDate formato={");
	}

	@Test
	public void parseDate() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseDate putID={valorDate} formato={dd/MM/yyyy} string={10/12/2026}");
		builder.append("<cmdLogMapa ");
		util.processar(builder.toString());
	}

	@Test
	public void parseStringSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseString putID={valorString} string={Uma string}");
		util.processar(builder.toString());
	}

	@Test
	public void parseCharacterSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseCharacter putID={valorString} string={U}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBooleanSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBoolean putID={valorString} string={true}");
		util.processar(builder.toString());
	}

	@Test
	public void parseLongSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseLong putID={valorLong} string={1000}");
		util.processar(builder.toString());
	}

	@Test
	public void parseIntegerSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseInteger putID={valorLong} string={1000}");
		util.processar(builder.toString());
	}

	@Test
	public void parseShortSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseShort putID={valorLong} string={1000}");
		util.processar(builder.toString());
	}

	@Test
	public void parseByteSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseByte putID={valorLong} string={100}");
		util.processar(builder.toString());
	}

	@Test
	public void parseLongFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseLong putID={valorLong} string={1000X}");
		util.processar(builder.toString());
	}

	@Test
	public void parseShortFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseShort putID={valorLong} string={1000X}");
		util.processar(builder.toString());
	}

	@Test
	public void parseByteFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseByte putID={valorLong} string={100X}");
		util.processar(builder.toString());
	}

	@Test
	public void parseIntegerFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseInteger putID={valorLong} string={1000X}");
		util.processar(builder.toString());
	}

	@Test
	public void parseDoubleSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseDouble putID={valorDouble} string={10.00}");
		util.processar(builder.toString());
	}

	@Test
	public void parseDoubleFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseDouble putID={valorDouble} string={10.00X}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigDecimalSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigDecimal putID={valorBD} string={10.00}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigDecimalFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigDecimal putID={valorBD} string={10.00X}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigIntegerSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigInteger putID={valorBI} string={1000}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigIntegerFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigInteger putID={valorBI} string={1000X}");
		util.processar(builder.toString());
	}

	@Test
	public void forNameSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classeString} string={java.lang.String}");
		util.processar(builder.toString());
	}

	@Test
	public void forNameFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classeString} string={java.lang.StringX}");
		util.processar(builder.toString());
	}

	@Test
	public void newInstanceSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classeString} string={java.lang.String}");
		builder.append("<cmdNewInstance getID={classeString} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void findSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classePessoa} string={reflexao.Pessoa}");
		builder.append("<cmdFind getID={classePessoa} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void find2Sucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdFind2 string={reflexao.Pessoa} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void find2Falha1() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdFind2 string={reflexao.PessoaX} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void find2Falha2() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdFind2 string={reflexao.Pessoa} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void persistSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdPersist getID={classePessoa} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void removeSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdRemove getID={classePessoa} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void mergeSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdMerge getID={classePessoa} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void findFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdFind ");
		util.processar(builder.toString());
	}

	@Test
	public void persistFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdPersist ");
		util.processar(builder.toString());
	}

	@Test
	public void removeFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdRemove ");
		util.processar(builder.toString());
	}

	@Test
	public void mergeFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdMerge ");
		util.processar(builder.toString());
	}

	@Test
	public void newInstanceFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdNewInstance getID={classeString} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void enumSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classeEnumMes} string={reflexao.Mes}");
		builder.append("<cmdEnum getID={classeEnumMes} putID={objetoEnum} string={FEVEREIRO}");
		util.processar(builder.toString());
	}

	@Test
	public void enumSucessoSemNome() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classeEnumMes} string={reflexao.Mes}");
		builder.append("<cmdEnum getID={classeEnumMes} putID={objetoEnum}");
		util.processar(builder.toString());
	}

	@Test
	public void enumFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classeEnumMes} string={java.lang.String}");
		builder.append("<cmdEnum getID={classeEnumMes} putID={objetoEnum} string={FEVEREIRO}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeAgendamento() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classePessoa} string={reflexao.Pessoa}");
		builder.append("<cmdNewInstance getID={classePessoa} putID={objetoPessoa}");
		builder.append("<cmdParseDate putID={dataAgend} formato={dd/MM/yyyy} string={25/02/1978}");
		builder.append("<cmdInvoke objeto={objetoPessoa} metodo={setAgendamento} argumentos={dataAgend}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeAgendamentoAndValor() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classePessoa} string={reflexao.Pessoa}");
		builder.append("<cmdNewInstance getID={classePessoa} putID={objetoPessoa}");
		builder.append("<cmdParseDate putID={dataAgend} formato={dd/MM/yyyy} string={04/01/2027}");
		builder.append("<cmdParseDouble putID={valorDouble} string={10.12}");
		builder.append(
				"<cmdInvoke objeto={objetoPessoa} metodo={agendamentoValor} argumentos={dataAgend, valorDouble}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeNullAgendamento() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classePessoa} string={reflexao.Pessoa}");
		builder.append("<cmdNewInstance getID={classePessoa} putID={objetoPessoa}");
		builder.append("<cmdParseDate putID={dataAgend} formato={dd/MM/yyyy} string={25/02/1978}");
		builder.append("<cmdInvokeNull objeto={objetoPessoa} metodo={setAgendamento} argumentos={dataAgend}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeAgendamentoFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classePessoa} string={reflexao.Pessoa}");
		builder.append("<cmdNewInstance getID={classePessoa} putID={objetoPessoa}");
		builder.append("<cmdParseDate putID={dataAgend} formato={dd/MM/yyyy} string={25/02/1978}");
		builder.append("<cmdInvoke objeto={objetoPessoa} metodo={setAgendamentoX} argumentos={dataAgend}");
		util.processar(builder.toString());
	}

	@Test
	public void constructorPessoa() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classePessoa} string={reflexao.Pessoa}");
		builder.append("<cmdParseString putID={nomePessoa} string={Nome Teste}");
		builder.append("<cmdConstructor getID={classePessoa} argumentos={nomePessoa}");
		util.processar(builder.toString());
	}

	@Test
	public void constructorPessoaFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classePessoa} string={reflexao.Pessoa}");
		builder.append("<cmdConstructor getID={classePessoa} argumentos={nomePessoa}");
		util.processar(builder.toString());
	}

	@Test
	public void vinculacaoTeste() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName putID={classeEscola} string={command.Escola}");
		builder.append("<cmdForName putID={classeEndereco} string={command.Endereco}");

		builder.append("<cmdNewInstance getID={classeEscola} putID={objetoEscola}");
		builder.append("<cmdNewInstance getID={classeEndereco} putID={objetoEndereco}");

		builder.append("<cmdInvoke objeto={objetoEscola} metodo={setEndereco} argumentos={objetoEndereco}");

		builder.append("<cmdParseString putID={nome} string={Nome da Escola}");
		builder.append("<cmdParseString putID={logr} string={Logradouro teste}");
		builder.append("<cmdInvoke objeto={objetoEndereco} metodo={setLogradouro} argumentos={logr}");
		builder.append("<cmdInvoke objeto={objetoEscola} metodo={setNome} argumentos={nome}");

		builder.append("<cmdLogObjeto objeto={objetoEscola}");
		builder.append("<cmdLogAtributo string={classeEscola}");
		builder.append("<cmdLogMapa ");

		util.processar(builder.toString());
	}

}