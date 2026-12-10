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
		util.processar("<cmdLog ");
	}

	@Test
	public void processarCommandLog2() {
		CommandUtil util = new CommandUtil();
		util.processar("<cmdLog2 ");
	}

	@Test
	public void processarCommandLog3() {
		CommandUtil util = new CommandUtil();
		util.processar("<cmdLog <cmdLog2 ");
	}
}