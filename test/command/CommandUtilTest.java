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
	public void processarCommandLog() {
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
		builder.append("<cmdParseDate id={parseDate} formato={dd/MM/yyyy} data={10/12/2026}");
		builder.append("<cmdLogMapa ");
		util.processar(builder.toString());
	}
}