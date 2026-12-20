package br.com.persist.assistencia;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import br.com.persist.assistencia.CommandUtil.Manager;

public class CommandUtil {
	private static final Logger LOG = Logger.getGlobal();
	private final Map<String, Object> mapa;
	private final List<Command> comandos;

	public CommandUtil() {
		comandos = new ArrayList<>();
		mapa = new HashMap<>();
	}

	public void processar(String string) {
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
				log("NAO_PROCESSADO=" + item.toString());
				return;
			}
		}
	}

	public void put(Manager manager) {
		mapa.put("manager", manager);
	}

	public static class Manager {
		Object find(Class<?> klass, Object chave) {
			log("find: class=" + klass + ", chave=" + chave);
			return null;
		}

		void persist(Object object) {
			log("persist: object=" + object);
		}

		Object merge(Object object) {
			log("merge: object=" + object);
			return null;
		}

		void remove(Object object) {
			log("remove: object=" + object);
		}
	}

	static void log(String string) {
		LOG.log(Level.INFO, string);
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
		indice = pos + prefixo.length();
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

	MapaComando() {
		putCommand(new ParseBigDecimalCommand());
		putCommand(new ParseBigIntegerCommand());
		putCommand(new ParseCharacterCommand());
		putCommand(new ParseBooleanCommand());
		putCommand(new ParseIntegerCommand());
		putCommand(new Constructor2Command());
		putCommand(new ConstructorCommand());
		putCommand(new NewInstanceCommand());
		putCommand(new ParseDoubleCommand());
		putCommand(new InvokeCommand(false));
		putCommand(new ParseStringCommand());
		putCommand(new InvokeCommand(true));
		putCommand(new ParseShortCommand());
		putCommand(new ParseFloatCommand());
		putCommand(new ParseDateCommand());
		putCommand(new ParseLongCommand());
		putCommand(new LogObjetoCommand());
		putCommand(new LogStringCommand());
		putCommand(new ParseByteCommand());
		putCommand(new ForNameCommand());
		putCommand(new LogMapaCommand());
		putCommand(new PersistCommand());
		putCommand(new LogKeyCommand());
		putCommand(new RemoveCommand());
		putCommand(new MergeCommand());
		putCommand(new Find2Command());
		putCommand(new Find3Command());
		putCommand(new FindCommand());
		putCommand(new EnumCommand());
		putCommand(new LogCommand());
	}

	Command getCloneCommand(String string) {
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

	void putCommand(Command command) {
		mapa.put(command.chave, command);
	}
}

abstract class Command {
	private static final Logger LOG = Logger.getGlobal();
	String manager = "manager";
	final String chave;
	String string;

	Command(String chave) {
		this.chave = chave;
	}

	abstract Command clonar();

	abstract boolean processar(Map<String, Object> mapa);

	String att(String atributo) {
		String procurado = atributo + "={";
		int pos = string.indexOf(procurado);
		if (pos == -1) {
			return null;
		}
		int indice = pos + procurado.length();
		pos += procurado.length();
		int pos2 = string.indexOf("}", indice);
		if (pos2 == -1) {
			return null;
		}
		return string.substring(pos, pos2);
	}

	String attObjeto() {
		return att("objeto");
	}

	String attString() {
		return att("string");
	}

	String attGetID() {
		return att("getID");
	}

	String attPutID() {
		return att("putID");
	}

	void log(String string) {
		LOG.log(Level.INFO, string);
	}

	@Override
	public String toString() {
		return chave + ": " + string;
	}
}

class LogCommand extends Command {
	public LogCommand() {
		super("Log");
	}

	@Override
	Command clonar() {
		return new LogCommand();
	}

	@Override
	boolean processar(Map<String, Object> mapa) {
		log(chave + ":" + string);
		return true;
	}
}

class LogMapaCommand extends Command {
	public LogMapaCommand() {
		super("LogMapa");
	}

	@Override
	Command clonar() {
		return new LogMapaCommand();
	}

	/**
	 * @param
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		log(chave + ":" + mapa);
		return true;
	}
}

class LogObjetoCommand extends Command {
	public LogObjetoCommand() {
		super("LogObjeto");
	}

	@Override
	Command clonar() {
		return new LogObjetoCommand();
	}

	/**
	 * @param objeto
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		Object objeto = mapa.get(attObjeto());
		log(chave + ":" + objeto);
		return true;
	}
}

class LogStringCommand extends Command {
	public LogStringCommand() {
		super("LogString");
	}

	@Override
	Command clonar() {
		return new LogStringCommand();
	}

	/**
	 * @param string
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		Object valor = mapa.get(attString());
		log(chave + ":" + valor);
		return true;
	}
}

class LogKeyCommand extends Command {
	public LogKeyCommand() {
		super("LogKey");
	}

	@Override
	Command clonar() {
		return new LogKeyCommand();
	}

	/**
	 * @param key
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		Object valor = mapa.get(att("key"));
		log(chave + ":" + valor);
		return true;
	}
}

class ParseDateCommand extends Command {
	public ParseDateCommand() {
		super("ParseDate");
	}

	@Override
	Command clonar() {
		return new ParseDateCommand();
	}

	/**
	 * @param formato string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		String formato = att("formato");
		try {
			DateFormat format = new SimpleDateFormat(formato);
			Object valor = format.parse(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseLongCommand extends Command {
	public ParseLongCommand() {
		super("ParseLong");
	}

	@Override
	Command clonar() {
		return new ParseLongCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Long valor = Long.valueOf(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseStringCommand extends Command {
	public ParseStringCommand() {
		super("ParseString");
	}

	@Override
	Command clonar() {
		return new ParseStringCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		mapa.put(attPutID(), attString());
		return true;
	}
}

class ParseCharacterCommand extends Command {
	public ParseCharacterCommand() {
		super("ParseCharacter");
	}

	@Override
	Command clonar() {
		return new ParseCharacterCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		String string = attString();
		Character character = string.charAt(0);
		mapa.put(attPutID(), character);
		return true;
	}
}

class ParseBooleanCommand extends Command {
	public ParseBooleanCommand() {
		super("ParseBoolean");
	}

	@Override
	Command clonar() {
		return new ParseBooleanCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		Boolean valor = Boolean.valueOf(attString());
		mapa.put(attPutID(), valor);
		return true;
	}
}

class ParseDoubleCommand extends Command {
	public ParseDoubleCommand() {
		super("ParseDouble");
	}

	@Override
	Command clonar() {
		return new ParseDoubleCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Double valor = Double.valueOf(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseFloatCommand extends Command {
	public ParseFloatCommand() {
		super("ParseFloat");
	}

	@Override
	Command clonar() {
		return new ParseFloatCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Float valor = Float.valueOf(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseIntegerCommand extends Command {
	public ParseIntegerCommand() {
		super("ParseInteger");
	}

	@Override
	Command clonar() {
		return new ParseIntegerCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Integer valor = Integer.valueOf(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseShortCommand extends Command {
	public ParseShortCommand() {
		super("ParseShort");
	}

	@Override
	Command clonar() {
		return new ParseShortCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Short valor = Short.valueOf(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseByteCommand extends Command {
	public ParseByteCommand() {
		super("ParseByte");
	}

	@Override
	Command clonar() {
		return new ParseByteCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Byte valor = Byte.valueOf(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseBigDecimalCommand extends Command {
	public ParseBigDecimalCommand() {
		super("ParseBigDecimal");
	}

	@Override
	Command clonar() {
		return new ParseBigDecimalCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			BigDecimal valor = new BigDecimal(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ParseBigIntegerCommand extends Command {
	public ParseBigIntegerCommand() {
		super("ParseBigInteger");
	}

	@Override
	Command clonar() {
		return new ParseBigIntegerCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			BigInteger valor = new BigInteger(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ForNameCommand extends Command {
	public ForNameCommand() {
		super("ForName");
	}

	@Override
	Command clonar() {
		return new ForNameCommand();
	}

	/**
	 * @param string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Class<?> valor = Class.forName(attString());
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class NewInstanceCommand extends Command {
	public NewInstanceCommand() {
		super("NewInstance");
	}

	@Override
	Command clonar() {
		return new NewInstanceCommand();
	}

	/**
	 * @param getID putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Class<?> klass = (Class<?>) mapa.get(attGetID());
			mapa.put(attPutID(), klass.newInstance());
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class FindCommand extends Command {
	public FindCommand() {
		super("Find");
	}

	@Override
	Command clonar() {
		return new FindCommand();
	}

	/**
	 * @param getID primaryKey putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Class<?> klass = (Class<?>) mapa.get(attGetID());
			Object key = mapa.get(att("primaryKey"));
			Manager m = (Manager) mapa.get(manager);
			mapa.put(attPutID(), m.find(klass, key));
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class Find2Command extends Command {
	public Find2Command() {
		super("Find2");
	}

	@Override
	Command clonar() {
		return new Find2Command();
	}

	/**
	 * @param string primaryKey putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		Class<?> klass = null;
		try {
			klass = Class.forName(attString());
		} catch (Exception ex) {
			return false;
		}
		try {
			Object key = mapa.get(att("primaryKey"));
			Manager m = (Manager) mapa.get(manager);
			mapa.put(attPutID(), m.find(klass, key));
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class Find3Command extends Command {
	public Find3Command() {
		super("Find3");
	}

	@Override
	Command clonar() {
		return new Find3Command();
	}

	/**
	 * @param string parseLong putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		Class<?> klass = null;
		try {
			klass = Class.forName(attString());
		} catch (Exception ex) {
			return false;
		}
		try {
			Long key = Long.valueOf(att("parseLong"));
			Manager m = (Manager) mapa.get(manager);
			mapa.put(attPutID(), m.find(klass, key));
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class PersistCommand extends Command {
	public PersistCommand() {
		super("Persist");
	}

	@Override
	Command clonar() {
		return new PersistCommand();
	}

	/**
	 * @param objeto
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Object objeto = mapa.get(attObjeto());
			Manager m = (Manager) mapa.get(manager);
			m.persist(objeto);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class MergeCommand extends Command {
	public MergeCommand() {
		super("Merge");
	}

	@Override
	Command clonar() {
		return new MergeCommand();
	}

	/**
	 * @param objeto
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Object objeto = mapa.get(attObjeto());
			Manager m = (Manager) mapa.get(manager);
			m.merge(objeto);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class RemoveCommand extends Command {
	public RemoveCommand() {
		super("Remove");
	}

	@Override
	Command clonar() {
		return new RemoveCommand();
	}

	/**
	 * @param objeto
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Object objeto = mapa.get(attObjeto());
			Manager m = (Manager) mapa.get(manager);
			m.remove(objeto);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class EnumCommand extends Command {
	public EnumCommand() {
		super("Enum");
	}

	@Override
	Command clonar() {
		return new EnumCommand();
	}

	/**
	 * @param getID string putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Class<?> klass = (Class<?>) mapa.get(attGetID());
			String nome = attString();
			Object valor = null;
			if (nome != null) {
				Object[] array = klass.getEnumConstants();
				for (Object item : array) {
					if (nome.equals(item.toString())) {
						valor = item;
					}
				}
			}
			mapa.put(attPutID(), valor);
			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

abstract class ArgsCommand extends Command {
	String argumentos = "argumentos";

	ArgsCommand(String chave) {
		super(chave);
	}

	List<Object> getArgumentos(Map<String, Object> mapa, String[] args) {
		List<Object> resposta = new ArrayList<>();
		for (String item : args) {
			item = item.trim();
			Object arg = mapa.get(item);
			resposta.add(arg);
		}
		return resposta;
	}

	Class<?>[] tipoParametros(List<Object> argumentos) {
		Class<?>[] resposta = new Class<?>[argumentos.size()];
		for (int i = 0; i < argumentos.size(); i++) {
			resposta[i] = argumentos.get(i).getClass();
		}
		return resposta;
	}

	Object[] valorParametros(List<Object> argumentos, boolean setNull) {
		Object[] resposta = new Object[argumentos.size()];
		if (setNull) {
			return resposta;
		}
		for (int i = 0; i < argumentos.size(); i++) {
			resposta[i] = argumentos.get(i);
		}
		return resposta;
	}
}

class InvokeCommand extends ArgsCommand {
	final boolean setNull;

	public InvokeCommand(boolean setNull) {
		super(setNull ? "InvokeNull" : "Invoke");
		this.setNull = setNull;
	}

	@Override
	Command clonar() {
		return new InvokeCommand(setNull);
	}

	/**
	 * @param objeto metodo argumentos
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Object objeto = mapa.get(attObjeto());
			String metodo = att("metodo");

			String[] args = att(argumentos).split(",");
			List<Object> argumentos = getArgumentos(mapa, args);

			Method method = objeto.getClass().getMethod(metodo, tipoParametros(argumentos));
			method.invoke(objeto, valorParametros(argumentos, setNull));

			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class ConstructorCommand extends ArgsCommand {
	public ConstructorCommand() {
		super("Constructor");
	}

	@Override
	Command clonar() {
		return new ConstructorCommand();
	}

	/**
	 * @param getID argumentos putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		try {
			Class<?> klass = (Class<?>) mapa.get(attGetID());

			String[] args = att(argumentos).split(",");
			List<Object> argumentos = getArgumentos(mapa, args);

			Constructor<?> constructor = klass.getConstructor(tipoParametros(argumentos));
			Object valor = constructor.newInstance(valorParametros(argumentos, false));
			mapa.put(attPutID(), valor);

			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}

class Constructor2Command extends ArgsCommand {
	public Constructor2Command() {
		super("Constructor2");
	}

	@Override
	Command clonar() {
		return new Constructor2Command();
	}

	/**
	 * @param string argumentos putID
	 */
	@Override
	boolean processar(Map<String, Object> mapa) {
		Class<?> klass = null;
		try {
			klass = Class.forName(attString());
		} catch (Exception ex) {
			return false;
		}
		try {
			String[] args = att(argumentos).split(",");
			List<Object> argumentos = getArgumentos(mapa, args);

			Constructor<?> constructor = klass.getConstructor(tipoParametros(argumentos));
			Object valor = constructor.newInstance(valorParametros(argumentos, false));
			mapa.put(attPutID(), valor);

			return true;
		} catch (Exception ex) {
			return false;
		}
	}
}