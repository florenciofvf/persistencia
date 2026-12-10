package br.com.persist.assistencia;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandUtil {
	private static List<Command> comandos = new ArrayList<>();
	private static Map<String, Object> mapa = new HashMap<>();

	private CommandUtil() {
	}

	public static void processar(String string) {
		List<String> listaStringComando = TokenString.getListaStringComando(string);
		MapaComando mapaComando = new MapaComando();
		for (String item : listaStringComando) {
			Command command = mapaComando.getCloneCommand(item);
			if (command == null) {
				return;
			}
			comandos.add(command);
		}
		for (Command item : comandos) {
			boolean processado = item.processar(mapa);
			if (!processado) {
				return;
			}
		}
	}

}

class TokenString {
	final String string;
	int indice;

	TokenString(String string) {
		this.string = string;
	}

	String proximo() {
		if (string == null) {
			return null;
		}
		String prefixo = "<cmd";
		int pos = string.indexOf(prefixo, indice);
		if (pos == -1) {
			return null;
		}
		indice += prefixo.length();
		pos += prefixo.length();
		int pos2 = string.indexOf(prefixo, indice);
		return pos2 == -1 ? string.substring(pos) : string.substring(pos, pos2);
	}

	static List<String> getListaStringComando(String string) {
		List<String> resposta = new ArrayList<>();
		TokenString tokenString = new TokenString(string);
		String stringComando = tokenString.proximo();
		while (stringComando != null) {
			resposta.add(stringComando);
			stringComando = tokenString.proximo();
		}
		return resposta;
	}
}

class MapaComando {
	Map<String, Command> mapa = new HashMap<>();

	Command getCloneCommand(String string) {
		if (string == null) {
			return null;
		}
		int pos = string.indexOf(" ");
		if (pos == -1) {
			return null;
		}
		String chave = string.substring(0, pos);
		Command command = mapa.get(chave);
		if (command == null) {
			return null;
		}
		Command clone = command.clonar();
		clone.string = string.substring(pos);
		return clone;
	}
}

abstract class Command {
	String string;

	abstract Command clonar();

	abstract boolean processar(Map<String, Object> mapa);
}