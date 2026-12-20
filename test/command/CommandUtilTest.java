package command;

import org.junit.Test;

import br.com.persist.assistencia.CommandUtil;

public class CommandUtilTest {
	private static final String NEW_INSTANCE_CLASS_PESSOA = "<cmdNewInstance getID={classePessoa} putID={objetoPessoa}";
	private static final String FOR_NAME_CLASS_PESSOA = "<cmdForName string={reflexao.Pessoa} putID={classePessoa}";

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
		builder.append("<cmdParseDate formato={dd/MM/yyyy} string={10/12/2026} putID={valorDate}");
		builder.append("<cmdLogMapa ");
		util.processar(builder.toString());
	}

	@Test
	public void parseStringSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseString string={Uma string} putID={valorString}");
		util.processar(builder.toString());
	}

	@Test
	public void parseCharacterSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseCharacter string={U} putID={valorCharacter}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBooleanSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBoolean string={true} putID={valorBoolean}");
		util.processar(builder.toString());
	}

	@Test
	public void parseLongSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseLong string={1000} putID={valorLong}");
		util.processar(builder.toString());
	}

	@Test
	public void parseLongFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseLong string={1000X} putID={valorLong}");
		util.processar(builder.toString());
	}

	@Test
	public void parseIntegerSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseInteger string={1000} putID={valorInteger}");
		util.processar(builder.toString());
	}

	@Test
	public void parseIntegerFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseInteger string={1000X} putID={valorInteger}");
		util.processar(builder.toString());
	}

	@Test
	public void parseShortSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseShort string={1000} putID={valorShort}");
		util.processar(builder.toString());
	}

	@Test
	public void parseShortFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseShort string={1000X} putID={valorShort}");
		util.processar(builder.toString());
	}

	@Test
	public void parseByteSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseByte string={100} putID={valorByte}");
		util.processar(builder.toString());
	}

	@Test
	public void parseByteFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseByte string={100X} putID={valorByte}");
		util.processar(builder.toString());
	}

	@Test
	public void parseDoubleSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseDouble string={10.00} putID={valorDouble}");
		util.processar(builder.toString());
	}

	@Test
	public void parseDoubleFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseDouble string={10.00X} putID={valorDouble}");
		util.processar(builder.toString());
	}

	@Test
	public void parseFloatSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseFloat string={10.00} putID={valorFloat}");
		util.processar(builder.toString());
	}

	@Test
	public void parseFloatFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseFloat string={10.00X} putID={valorFloat}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigDecimalSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigDecimal string={10.00} putID={valorBD}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigDecimalFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigDecimal string={10.00X} putID={valorBD}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigIntegerSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigInteger string={1000} putID={valorBI}");
		util.processar(builder.toString());
	}

	@Test
	public void parseBigIntegerFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseBigInteger string={1000X} putID={valorBI}");
		util.processar(builder.toString());
	}

	@Test
	public void forNameSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName string={java.lang.String} putID={classeString}");
		util.processar(builder.toString());
	}

	@Test
	public void forNameFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName string={java.lang.StringX} putID={classeString}");
		util.processar(builder.toString());
	}

	@Test
	public void newInstanceSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName string={java.lang.String} putID={classeString}");
		builder.append("<cmdNewInstance getID={classeString} putID={objeto}");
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
	public void findSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append(FOR_NAME_CLASS_PESSOA);
		builder.append("<cmdFind getID={classePessoa} putID={objeto}");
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
	public void find3Sucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdFind3 string={reflexao.Pessoa} parseLong={1} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void find3Falha1() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdFind3 string={reflexao.PessoaX} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void find3Falha2() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdFind3 string={reflexao.Pessoa} putID={objeto}");
		util.processar(builder.toString());
	}

	@Test
	public void persistSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdPersist objeto={objetoPessoa}");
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
	public void removeSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdRemove objeto={objetoPessoa}");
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
	public void mergeSucesso() {
		CommandUtil util = new CommandUtil();
		util.put(new CommandUtil.Manager());
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdMerge objeto={objetoPessoa}");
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
	public void enumSucesso() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName string={reflexao.Mes} putID={classeEnumMes}");
		builder.append("<cmdEnum getID={classeEnumMes} string={FEVEREIRO} putID={objetoEnum}");
		util.processar(builder.toString());
	}

	@Test
	public void enumSucessoSemNome() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName string={reflexao.Mes} putID={classeEnumMes}");
		builder.append("<cmdEnum getID={classeEnumMes} putID={objetoEnum}");
		util.processar(builder.toString());
	}

	@Test
	public void enumFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName string={java.lang.String} putID={classeEnumMes}");
		builder.append("<cmdEnum getID={classeEnumMes} string={FEVEREIRO} putID={objetoEnum}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeAgendamento() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append(FOR_NAME_CLASS_PESSOA);
		builder.append(NEW_INSTANCE_CLASS_PESSOA);
		builder.append("<cmdParseDate formato={dd/MM/yyyy} string={12/12/2026} putID={dataAgend}");
		builder.append("<cmdInvoke objeto={objetoPessoa} metodo={setAgendamento} argumentos={dataAgend}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeAgendamentoAndValor() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append(FOR_NAME_CLASS_PESSOA);
		builder.append(NEW_INSTANCE_CLASS_PESSOA);
		builder.append("<cmdParseDate formato={dd/MM/yyyy} string={04/01/2027} putID={dataAgend}");
		builder.append("<cmdParseDouble putID={valorDouble} string={10.12}");
		builder.append(
				"<cmdInvoke objeto={objetoPessoa} metodo={agendamentoValor} argumentos={dataAgend, valorDouble}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeNullAgendamento() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append(FOR_NAME_CLASS_PESSOA);
		builder.append(NEW_INSTANCE_CLASS_PESSOA);
		builder.append("<cmdParseDate formato={dd/MM/yyyy} string={25/02/1978} putID={dataAgend}");
		builder.append("<cmdInvokeNull objeto={objetoPessoa} metodo={setAgendamento} argumentos={dataAgend}");
		util.processar(builder.toString());
	}

	@Test
	public void invokeAgendamentoFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append(FOR_NAME_CLASS_PESSOA);
		builder.append(NEW_INSTANCE_CLASS_PESSOA);
		builder.append("<cmdParseDate formato={dd/MM/yyyy} string={25/02/1978} putID={dataAgend}");
		builder.append("<cmdInvoke objeto={objetoPessoa} metodo={setAgendamentoX} argumentos={dataAgend}");
		util.processar(builder.toString());
	}

	@Test
	public void constructorPessoa() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append(FOR_NAME_CLASS_PESSOA);
		builder.append("<cmdParseString string={Nome Teste} putID={nomePessoa}");
		builder.append("<cmdConstructor getID={classePessoa} argumentos={nomePessoa}");
		util.processar(builder.toString());
	}

	@Test
	public void constructorPessoaFalha() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append(FOR_NAME_CLASS_PESSOA);
		builder.append("<cmdConstructor getID={classePessoa} argumentos={nomePessoa}");
		util.processar(builder.toString());
	}

	@Test
	public void constructor2Pessoa() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseString string={Nome Teste} putID={nomePessoa}");
		builder.append("<cmdConstructor2 string={reflexao.Pessoa} argumentos={nomePessoa}");
		util.processar(builder.toString());
	}

	@Test
	public void constructor2PessoaFalha1() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdConstructor2 string={reflexao.PessoaX} argumentos={nomePessoa}");
		util.processar(builder.toString());
	}

	@Test
	public void constructor2PessoaFalha2() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdParseLong string={10} putID={nomePessoa}");
		builder.append("<cmdConstructor2 string={reflexao.Pessoa} argumentos={nomePessoa}");
		util.processar(builder.toString());
	}

	@Test
	public void vinculacaoTeste() {
		CommandUtil util = new CommandUtil();
		StringBuilder builder = new StringBuilder();
		builder.append("<cmdForName string={command.Escola} putID={classeEscola}");
		builder.append("<cmdForName string={command.Endereco} putID={classeEndereco}");

		builder.append("<cmdNewInstance getID={classeEscola} putID={objetoEscola}");
		builder.append("<cmdNewInstance getID={classeEndereco} putID={objetoEndereco}");

		builder.append("<cmdInvoke objeto={objetoEscola} metodo={setEndereco} argumentos={objetoEndereco}");

		builder.append("<cmdParseString string={Nome da Escola} putID={nome}");
		builder.append("<cmdParseString string={Logradouro teste} putID={logr}");
		builder.append("<cmdInvoke objeto={objetoEndereco} metodo={setLogradouro} argumentos={logr}");
		builder.append("<cmdInvoke objeto={objetoEscola} metodo={setNome} argumentos={nome}");

		builder.append("<cmdLogObjeto objeto={objetoEscola}");
		builder.append("<cmdLogString string={classeEscola}");
		builder.append("<cmdLogKey key={objetoEndereco}");
		builder.append("<cmdLogMapa ");

		util.processar(builder.toString());
	}
}