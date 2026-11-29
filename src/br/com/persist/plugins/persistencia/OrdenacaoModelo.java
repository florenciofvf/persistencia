package br.com.persist.plugins.persistencia;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

import br.com.persist.abstrato.AbstratoTableModel;
import br.com.persist.assistencia.Constantes;
import br.com.persist.assistencia.Util;
import br.com.persist.componente.SetLista.Coletor;
import br.com.persist.plugins.conexao.Conexao;
import br.com.persist.plugins.objeto.ObjetoUtil;

public class OrdenacaoModelo extends AbstratoTableModel {
	private final transient PersistenciaModelo model;
	private static final long serialVersionUID = 1L;
	private transient Linha[] linhas;
	private boolean descendente;
	private boolean numero;
	private int coluna;

	public OrdenacaoModelo(PersistenciaModelo model) {
		this.model = Objects.requireNonNull(model);
		iniArray();
	}

	public void iniArray() {
		linhas = new Linha[model.getRowCount()];
		for (int i = 0; i < linhas.length; i++) {
			linhas[i] = new Linha(i);
		}
	}

	public void ordenar(int coluna, boolean numero, boolean descendente) {
		this.descendente = descendente;
		this.coluna = coluna;
		this.numero = numero;
		Arrays.sort(linhas);
		fireTableDataChanged();
	}

	public PersistenciaModelo getModelo() {
		return model;
	}

	@Override
	public int getRowCount() {
		return model.getRowCount();
	}

	@Override
	public int getColumnCount() {
		return model.getColumnCount();
	}

	public int getTotalColunas() {
		return model.listarColunasTabela().size();
	}

	@Override
	public String getColumnName(int column) {
		return model.getColumnName(column);
	}

	public void atualizarSequencias(Map<String, String> mapaSequencia) {
		model.atualizarSequencias(mapaSequencia);
	}

	public String getNomeColunas(String apelido) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < getColumnCount(); i++) {
			if (sb.length() > 0) {
				sb.append(", ");
			}
			if (!Util.isEmpty(apelido)) {
				sb.append(apelido + ".");
			}
			sb.append(getColumnName(i));
		}
		return sb.toString();
	}

	public List<String> getListaNomeColunasObrigatorias() {
		return model.getListaNomeColunasObrigatorias();
	}

	public List<String> getListaNomeColunasPreenchidas(boolean comChaves, int indice) {
		return model.getListaNomeColunasPreenchidas(comChaves, linhas[indice].indice);
	}

	public boolean contemCampoVazio(boolean comChaves, int indice) {
		return model.contemCampoVazio(comChaves, linhas[indice].indice);
	}

	public List<String> getListaNomeColunas(boolean comChaves) {
		return model.getListaNomeColunas(comChaves);
	}

	public List<Coluna> getColunas(List<String> nomes) {
		return model.getColunas(nomes);
	}

	public String detalhesExcecao() {
		return model.detalhesExcecao();
	}

	@Override
	public Class<?> getColumnClass(int columnIndex) {
		return model.getColumnClass(columnIndex);
	}

	public Coluna getColuna(int indice) {
		return model.getColuna(indice);
	}

	public Coluna getColuna(String nome) {
		return model.getColuna(nome);
	}

	public int getIndice(Coluna coluna) {
		return model.getIndice(coluna.getNome());
	}

	public int excluirRegistro(int rowIndex, String prefixoNomeTabela, boolean comWhere, Conexao conexao,
			AtomicBoolean confirmarCadaItem) {
		return model.excluir(linhas[rowIndex].indice, prefixoNomeTabela, comWhere, conexao, confirmarCadaItem);
	}

	public void excluirRegistro(int rowIndex, String prefixoNomeTabela, boolean comWhere, Conexao conexao) {
		model.excluir(linhas[rowIndex].indice, prefixoNomeTabela, comWhere, conexao);
	}

	public List<Object> getRegistro(int rowIndex) {
		return model.getRegistro(linhas[rowIndex].indice);
	}

	public void getDados(int rowIndex, StringBuilder sb, Coletor coletor, Conexao conexao) {
		model.getDados(linhas[rowIndex].indice, sb, coletor, conexao);
	}

	public Map<String, Object> getMap(int rowIndex, Coletor coletor) {
		return model.getMap(linhas[rowIndex].indice, coletor);
	}

	public String getUpdate(int rowIndex, String prefixoNomeTabela, Coletor coletor, boolean comWhere, Conexao conexao)
			throws PersistenciaException {
		return model.getUpdate(linhas[rowIndex].indice, prefixoNomeTabela, coletor, comWhere, conexao);
	}

	public String gerarEntidades(int[] linhas, Coletor coletor, String entidade, String metodoSet) {
		Map<String, String> campoChave = ObjetoUtil.criarMapeamentoCampoAUmaChave(metodoSet, false);
		List<Coluna> colunas = selecionar(coletor.getLista(), campoChave);
		if (colunas.isEmpty()) {
			return "";
		}
		StringBuilder builder = new StringBuilder();
		builder.append("List<" + entidade + "> lista = new ArrayList<>();" + Constantes.QL);
		builder.append(entidade + " item = null;" + Constantes.QL2);
		for (int itemLinha : linhas) {
			builder.append("item = new " + entidade + "();" + Constantes.QL);
			List<Object> registro = getRegistro(itemLinha);
			for (Coluna itemColuna : colunas) {
				Object valor = registro.get(itemColuna.getIndice());
				itemColuna.set(valor, builder);
			}
			builder.append("lista.add(item);" + Constantes.QL2);
		}
		return builder.toString();
	}

	private List<Coluna> selecionar(List<String> lista, Map<String, String> campoChave) {
		List<Coluna> resposta = new ArrayList<>();
		for (Coluna item : model.getColunas()) {
			if (!lista.contains(item.getNome())) {
				continue;
			}
			String nomeMetodoSet = campoChave.get(item.getNome());
			if (!Util.isEmpty(nomeMetodoSet)) {
				item.setNomeMetodoSet(nomeMetodoSet);
				resposta.add(item);
			}
		}
		return ordenar(resposta, campoChave);
	}

	private List<Coluna> ordenar(List<Coluna> resposta, Map<String, String> campoChave) {
		List<Coluna> lista = new ArrayList<>();
		for (String chave : campoChave.keySet()) {
			Coluna col = get(resposta, chave);
			if (col != null) {
				lista.add(col);
			}
		}
		return lista;
	}

	private Coluna get(List<Coluna> resposta, String chave) {
		for (Coluna item : resposta) {
			if (chave.equals(item.getNome())) {
				return item;
			}
		}
		return null;
	}

	public String gerarFragmentos(int[] linhas, String template) {
		StringBuilder builder = new StringBuilder();
		List<Coluna> fragmentos = estruturar(template);
		for (int itemLinha : linhas) {
			List<Object> registro = getRegistro(itemLinha);
			for (Coluna colFrag : fragmentos) {
				if (colFrag.getFragmento() != null) {
					builder.append(colFrag.getFragmento());
				} else {
					Object valor = registro.get(colFrag.getIndice());
					builder.append(colFrag.get(valor, null));
				}
			}
			builder.append(Constantes.QL);
		}
		return builder.toString();
	}

	private List<Coluna> estruturar(String template) {
		List<Coluna> colunas = new ArrayList<>();
		int[] ponto = getPonto(template);
		while (ponto.length == 2) {
			String antes = template.substring(0, ponto[0]);
			if (!Util.isEmpty(antes)) {
				Coluna colFragmento = new Coluna(null, -1);
				colFragmento.setFragmento(antes);
				colunas.add(colFragmento);
			}
			String strPonto = template.substring(ponto[0] + 1, ponto[1]).trim();
			Coluna colPonto = getColuna(strPonto);
			if (colPonto == null) {
				Coluna colFragmento = new Coluna(null, -1);
				colFragmento.setFragmento("{" + strPonto + "}");
				colunas.add(colFragmento);
			} else {
				colunas.add(colPonto);
			}
			int pos = ponto[1];
			if (pos < template.length()) {
				pos++;
			}
			template = template.substring(pos);
			ponto = getPonto(template);
		}
		if (!Util.isEmpty(template)) {
			Coluna colFragmento = new Coluna(null, -1);
			colFragmento.setFragmento(template);
			colunas.add(colFragmento);
		}
		return colunas;
	}

	private int[] getPonto(String template) {
		int pos = template.indexOf("{");
		if (pos == -1) {
			return new int[0];
		}
		int pos2 = template.indexOf("}", pos + 1);
		if (pos2 == -1) {
			return new int[] { pos, template.length() };
		}
		return new int[] { pos, pos2 };
	}

	public String getUpdate(String prefixoNomeTabela, Coletor coletor, boolean comWhere, Conexao conexao)
			throws PersistenciaException {
		return model.getUpdate(prefixoNomeTabela, coletor, comWhere, conexao);
	}

	public String getDelete(int rowIndex, String prefixoNomeTabela, boolean comWhere, Conexao conexao)
			throws PersistenciaException {
		return model.getDelete(linhas[rowIndex].indice, prefixoNomeTabela, comWhere, conexao);
	}

	public String getDelete(String prefixoNomeTabela, boolean comWhere, Conexao conexao) throws PersistenciaException {
		return model.getDelete(prefixoNomeTabela, comWhere, conexao);
	}

	public String getInsert(int rowIndex, String prefixoNomeTabela, Coletor coletor, Conexao conexao) {
		return model.getInsert(linhas[rowIndex].indice, prefixoNomeTabela, coletor, conexao);
	}

	public String getInsert(String prefixoNomeTabela, Coletor coletor, Conexao conexao) {
		return model.getInsert(prefixoNomeTabela, coletor, conexao);
	}

	public List<IndiceValor> getValoresChaves(int rowIndex) {
		return model.getValoresChaves(linhas[rowIndex].indice);
	}

	public Map<String, String> getMapaChaves(int rowIndex, Conexao conexao) {
		return model.getMapaChaves(linhas[rowIndex].indice, conexao);
	}

	public List<Registro> listarRegistrosChave(List<Integer> indices, Conexao conexao) {
		List<Registro> registros = new ArrayList<>();
		List<Coluna> chaves = model.getChaves();
		for (Integer ind : indices) {
			Registro registro = model.criarRegistro(chaves, linhas[ind].indice, conexao);
			registros.add(registro);
		}
		return registros;
	}

	public void excluirValoresChaves(List<List<IndiceValor>> listaValores) {
		for (List<IndiceValor> lista : listaValores) {
			model.excluirValoresChaves(lista);
		}
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		return model.getValueAt(linhas[rowIndex].indice, columnIndex);
	}

	@Override
	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return model.isCellEditable(linhas[rowIndex].indice, columnIndex);
	}

	@Override
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		model.setValueAt(aValue, linhas[rowIndex].indice, columnIndex);
	}

	private class Linha implements Comparable<Linha> {
		private final int indice;

		private Linha(int indice) {
			this.indice = indice;
		}

		@Override
		public int compareTo(Linha o) {
			String string = (String) model.getValueAt(indice, coluna);
			String outra = (String) model.getValueAt(o.indice, coluna);

			if (numero) {
				Long valor = Util.isEmpty(string) ? 0 : Long.valueOf(string);
				Long outro = Util.isEmpty(outra) ? 0 : Long.valueOf(outra);
				if (descendente) {
					return valor.compareTo(outro);
				}
				return outro.compareTo(valor);
			} else {
				string = Util.isEmpty(string) ? Constantes.VAZIO : string;
				outra = Util.isEmpty(outra) ? Constantes.VAZIO : outra;
				if (descendente) {
					return string.compareTo(outra);
				}
				return outra.compareTo(string);
			}
		}

		@Override
		public boolean equals(Object obj) {
			if (obj == this) {
				return true;
			}
			if (obj instanceof Linha) {
				Linha outro = (Linha) obj;
				return indice == outro.indice;
			}
			return false;
		}

		@Override
		public int hashCode() {
			return indice;
		}
	}
}