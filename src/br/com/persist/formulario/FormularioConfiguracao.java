package br.com.persist.formulario;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ItemEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.SpinnerNumberModel;

import br.com.persist.abstrato.AbstratoConfiguracao;
import br.com.persist.abstrato.Atalho;
import br.com.persist.assistencia.Constantes;
import br.com.persist.assistencia.Mensagens;
import br.com.persist.assistencia.Muro;
import br.com.persist.assistencia.Preferencias;
import br.com.persist.assistencia.SwingConstantes;
import br.com.persist.assistencia.Util;
import br.com.persist.componente.Button;
import br.com.persist.componente.ButtonGrupo;
import br.com.persist.componente.CheckBox;
import br.com.persist.componente.ComboBox;
import br.com.persist.componente.Label;
import br.com.persist.componente.Panel;
import br.com.persist.componente.PanelCenter;
import br.com.persist.componente.RadioButton;
import br.com.persist.componente.Spinner;
import br.com.persist.componente.TabbedPane;
import br.com.persist.componente.TextField;
import br.com.persist.main.Main;

public class FormularioConfiguracao extends AbstratoConfiguracao {
	protected static final String[] TAMANHOS = { "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "18",
			"20", "22" };
	protected static final String[] FONTES = GraphicsEnvironment.getLocalGraphicsEnvironment()
			.getAvailableFontFamilyNames();
	private final CheckBox chkAplicarLarguraAoAbrirArquivo = criarCheckBox("label.aplicar_largura_ao_abrir_arq_objeto");
	private final CheckBox chkAplicarAlturaAoAbrirArquivo = criarCheckBox("label.aplicar_altura_ao_abrir_arq_objeto");
	private final CheckBox chkAbortarArrastoAbasFichario = criarCheckBox("label.abortar_arrasto_abas_fichario");
	private final CheckBox chkFecharComESCFormulario = criarCheckBox("label.fechar_com_esc_formulario");
	private final CheckBox chkAbrirFormularioDireita = criarCheckBox("label.abrir_formulario_direita");
	private final CheckBox chkAbrirFormularioAbaixo = criarCheckBox("label.abrir_formulario_abaixo");
	private final CheckBox chkFecharComESCInternal = criarCheckBox("label.fechar_com_esc_internal");
	private final CheckBox chkFecharComESCDialogo = criarCheckBox("label.fechar_com_esc_dialogo");
	private final Spinner txtTotalConfirmacao = new Spinner(new SpinnerNumberModel(0, 0, 10, 1));
	private final Spinner txtSegundosMensagem = new Spinner(new SpinnerNumberModel(1, 1, 30, 1));
	private final CheckBox chkMonitorPreferencial = criarCheckBox("label.monitor_preferencial");
	private final Button buttonAplicarLA = criarButton("label.aplicar_largura_altura");
	private final CheckBox chkFicharioScroll = criarCheckBox("label.fichario_scroll");
	private final CheckBox chkDesenharERTEditor = criarCheckBox("label.desenhar_ERT");
	private final CheckBox chkTituloAbaMin = criarCheckBox("label.titulo_aba_min");
	private ComboBox<String> comboSize = new ComboBox<>(TAMANHOS);
	private ComboBox<String> comboFontes = new ComboBox<>(FONTES);
	private final TextField txtFormFichaDialogo = new TextField();
	private final TextField txtDimensaoMensagem = new TextField();
	private final TextField txtDefinirLargura = new TextField();
	private final Button buttonConectaDesconecta = new Button();
	private final TextField txtDefinirAltura = new TextField();
	private final TextField txtFormDialogo = new TextField();
	private static final long serialVersionUID = 1L;
	private final transient NomeValor[] posicoes = {
			new NomeValor("label.acima", SwingConstantes.TOP, NomeValor.POSICAO_ABA),
			new NomeValor("label.esquerdo", SwingConstantes.LEFT, NomeValor.POSICAO_ABA),
			new NomeValor("label.abaixo", SwingConstantes.BOTTOM, NomeValor.POSICAO_ABA),
			new NomeValor("label.direito", SwingConstantes.RIGHT, NomeValor.POSICAO_ABA) };

	public FormularioConfiguracao(Formulario formulario) {
		super(formulario, Mensagens.getTituloAplicacao());
		montarLayout();
		configurar();
	}

	static CheckBox criarCheckBox(String chaveRotulo) {
		return new CheckBox(FormularioMensagens.getString(chaveRotulo), false);
	}

	static Button criarButton(String chaveRotulo) {
		return new Button(FormularioMensagens.getString(chaveRotulo), false);
	}

	private void montarLayout() {
		chkAplicarLarguraAoAbrirArquivo.setSelected(Preferencias.isAplicarLarguraAoAbrirArquivoObjeto());
		chkAplicarAlturaAoAbrirArquivo.setSelected(Preferencias.isAplicarAlturaAoAbrirArquivoObjeto());
		PanelCenter panelPosicoes = criarPainelGrupo(posicoes, Preferencias.getPosicaoAbaFichario());
		chkAbortarArrastoAbasFichario.setSelected(Preferencias.isAbortarArrastoAbasFichario());
		chkAbrirFormularioDireita.setSelected(Preferencias.isAbrirFormularioDireita());
		chkFecharComESCFormulario.setSelected(Preferencias.isFecharComESCFormulario());
		chkAbrirFormularioAbaixo.setSelected(Preferencias.isAbrirFormularioAbaixo());
		chkDesenharERTEditor.setSelected(Preferencias.isDesenharEspacoRetornoTab());
		chkFecharComESCInternal.setSelected(Preferencias.isFecharComESCInternal());
		txtDefinirLargura.setText("" + Preferencias.getPorcHorizontalLocalForm());
		chkFecharComESCDialogo.setSelected(Preferencias.isFecharComESCDialogo());
		chkMonitorPreferencial.setSelected(Preferencias.isMonitorPreferencial());
		txtDefinirAltura.setText("" + Preferencias.getPorcVerticalLocalForm());
		chkFicharioScroll.setSelected(Preferencias.isFicharioComRolagem());
		txtTotalConfirmacao.setValue(Preferencias.getTotalConfirmacao());
		txtSegundosMensagem.setValue(Preferencias.getSegundosMensagem());
		txtFormFichaDialogo.setText(Preferencias.getFormFichaDialogo());
		txtDimensaoMensagem.setText(Preferencias.getDimensaoMensagem());
		chkTituloAbaMin.setSelected(Preferencias.isTituloAbaMin());
		txtFormDialogo.setText(Preferencias.getFormDialogo());

		Font font = Preferencias.getFontPreferencia();
		if (font != null) {
			comboFontes.setSelectedItem(font.getName());
			comboSize.setSelectedItem("" + font.getSize());
		}

		Muro muro = new Muro();
		Label tituloLocalAbas = criarLabelTituloRotulo("label.local_abas");
		Label email = criarLabelTitulo("contato");
		email.setText(email.getText() + " - " + Mensagens.getString("versao"));
		muro.camada(Muro.panelGridBorderBottom(email, tituloLocalAbas, panelPosicoes));
		muro.camada(
				Muro.panelGridBorderBottom(new PanelCenter(criarLabel("label.form_ficha_dialogo"), txtFormFichaDialogo),
						new PanelCenter(criarLabel("label.form_dialogo"), txtFormDialogo),
						new PanelCenter(criarLabel("label.dimensao_mensagem"), txtDimensaoMensagem),
						new PanelCenter(criarLabel("label.total_confirmacao"), txtTotalConfirmacao),
						new PanelCenter(criarLabel("label.segundos_mensagem"), txtSegundosMensagem)));
		muro.camada(Muro.panelGridBorderBottom(new PanelCenter(criarLabel("label.definir_largura"), txtDefinirLargura),
				new PanelCenter(criarLabel("label.definir_altura"), txtDefinirAltura),
				new PanelCenter(buttonAplicarLA)));
		muro.camada(Muro.panelGridBorderBottom(new PanelCenter(buttonConectaDesconecta)));
		muro.camada(Muro.panelGrid(chkAplicarLarguraAoAbrirArquivo, chkAplicarAlturaAoAbrirArquivo,
				chkAbortarArrastoAbasFichario, chkDesenharERTEditor, chkMonitorPreferencial, chkAbrirFormularioDireita,
				chkAbrirFormularioAbaixo, chkFecharComESCFormulario, chkFecharComESCInternal, chkFecharComESCDialogo,
				chkTituloAbaMin, chkFicharioScroll));
		if (Preferencias.isMonitorPreferencial()) {
			Point location = formulario.getLocation();
			String pref = Preferencias.getString(Constantes.GC_PREFERENCIAL);
			String form = Preferencias.getString(Constantes.GC_O_FORMULARIO);
			muro.camada(Muro.panelGridBorderTop(
					criarLabelTituloRotulo("label.monitor_preferencial", location.x, location.y),
					new PainelMonitorPreferencial(pref, form)));
		}
		muro.camada(Muro.panelGridBorderTop(criarLabelTituloRotulo("label.pref_fonte_editores"),
				new PanelCenter(criarLabel("label.fonte"), comboFontes, criarLabel("label.tamanho"), comboSize)));
		muro.camada(getPanelAtalhos(140));
		add(BorderLayout.CENTER, muro);
	}

	private void configurar() {
		comboFontes.addItemListener(FormularioConfiguracao.this::alterarFonteNome);
		comboSize.addItemListener(FormularioConfiguracao.this::alterarFonteSize);
		chkFicharioScroll.addActionListener(e -> {
			Preferencias.setFicharioComRolagem(chkFicharioScroll.isSelected());
			formulario.setTabLayoutPolicy(Preferencias.isFicharioComRolagem() ? TabbedPane.SCROLL : TabbedPane.WRAP);
		});
		chkDesenharERTEditor
				.addActionListener(e -> Preferencias.setDesenharEspacoRetornoTab(chkDesenharERTEditor.isSelected()));
		chkFecharComESCFormulario
				.addActionListener(e -> Preferencias.setFecharComESCFormulario(chkFecharComESCFormulario.isSelected()));
		chkFecharComESCInternal
				.addActionListener(e -> Preferencias.setFecharComESCInternal(chkFecharComESCInternal.isSelected()));
		txtFormFichaDialogo.addActionListener(e -> Preferencias.setFormFichaDialogo(txtFormFichaDialogo.getText()));
		txtDimensaoMensagem.addActionListener(e -> Preferencias.setDimensaoMensagem(txtDimensaoMensagem.getText()));
		txtTotalConfirmacao.addChangeListener(e -> Preferencias.setTotalConfirmacao(getTotalConfirmacao()));
		txtSegundosMensagem.addChangeListener(e -> Preferencias.setSegundosMensagem(getSegundosMensagem()));
		chkFecharComESCDialogo
				.addActionListener(e -> Preferencias.setFecharComESCDialogo(chkFecharComESCDialogo.isSelected()));
		chkMonitorPreferencial
				.addActionListener(e -> Preferencias.setMonitorPreferencial(chkMonitorPreferencial.isSelected()));
		chkAplicarLarguraAoAbrirArquivo.addActionListener(
				e -> Preferencias.setAplicarLarguraAoAbrirArquivoObjeto(chkAplicarLarguraAoAbrirArquivo.isSelected()));
		chkAbrirFormularioDireita
				.addActionListener(e -> Preferencias.setAbrirFormularioDireita(chkAbrirFormularioDireita.isSelected()));
		chkAbrirFormularioAbaixo
				.addActionListener(e -> Preferencias.setAbrirFormularioAbaixo(chkAbrirFormularioAbaixo.isSelected()));
		chkTituloAbaMin.addActionListener(e -> Preferencias.setTituloAbaMin(chkTituloAbaMin.isSelected()));
		chkAplicarAlturaAoAbrirArquivo.addActionListener(
				e -> Preferencias.setAplicarAlturaAoAbrirArquivoObjeto(chkAplicarAlturaAoAbrirArquivo.isSelected()));
		chkAbortarArrastoAbasFichario.addActionListener(
				e -> Preferencias.setAbortarArrastoAbasFichario(chkAbortarArrastoAbasFichario.isSelected()));
		txtFormDialogo.addActionListener(e -> Preferencias.setFormDialogo(txtFormDialogo.getText()));
		buttonConectaDesconecta.addActionListener(e -> buttonConectaDesconectaHandler());
		txtDefinirLargura.addActionListener(e -> definirLargura());
		txtDefinirAltura.addActionListener(e -> definirAltura());
		txtFormFichaDialogo.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Preferencias.setFormFichaDialogo(txtFormFichaDialogo.getText());
			}
		});
		txtDimensaoMensagem.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Preferencias.setDimensaoMensagem(txtDimensaoMensagem.getText());
			}
		});
		txtTotalConfirmacao.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Preferencias.setTotalConfirmacao(getTotalConfirmacao());
			}
		});
		txtSegundosMensagem.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Preferencias.setSegundosMensagem(getSegundosMensagem());
			}
		});
		txtFormDialogo.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				Preferencias.setFormDialogo(txtFormDialogo.getText());
			}
		});
		buttonAplicarLA.addActionListener(e -> {
			definirLargura();
			definirAltura();
		});
		txtDefinirLargura.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				definirLargura();
			}
		});
		txtDefinirAltura.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				definirAltura();
			}
		});
		buttonConectaDesconectaText();
	}

	private int getTotalConfirmacao() {
		return Util.getInt(txtTotalConfirmacao.getValue().toString(), Preferencias.getTotalConfirmacao());
	}

	private int getSegundosMensagem() {
		return Util.getInt(txtSegundosMensagem.getValue().toString(), Preferencias.getSegundosMensagem());
	}

	private void alterarFonteNome(ItemEvent e) {
		if (ItemEvent.SELECTED == e.getStateChange()) {
			Object object = comboFontes.getSelectedItem();
			if (object instanceof String) {
				alterarNomeFonte((String) object);
			}
		}
	}

	private void alterarFonteSize(ItemEvent e) {
		if (ItemEvent.SELECTED == e.getStateChange()) {
			Object object = comboSize.getSelectedItem();
			if (object instanceof String) {
				alterarSizeFonte(Integer.parseInt((String) object));
			}
		}
	}

	private void alterarNomeFonte(String nome) {
		Font font = Preferencias.getFontPreferencia();
		int style = font != null ? font.getStyle() : 0;
		int size = font != null ? font.getSize() : 12;
		Preferencias.setFontPreferencia(new Font(nome, style, size));
	}

	private void alterarSizeFonte(int size) {
		Font font = Preferencias.getFontPreferencia();
		int style = font != null ? font.getStyle() : 0;
		String nome = font != null ? font.getName() : "Arial";
		Preferencias.setFontPreferencia(new Font(nome, style, size));
	}

	private void buttonConectaDesconectaHandler() {
		Preferencias.setDesconectado(!Preferencias.isDesconectado());
		buttonConectaDesconectaText();
	}

	private void buttonConectaDesconectaText() {
		buttonConectaDesconecta
				.setText("MANTER " + (Preferencias.isDesconectado() ? Constantes.CONECTADO : Constantes.DESCONECTADO));
		setBorder(BorderFactory.createTitledBorder(Mensagens.getTituloAplicacao()));
		formulario.atualizarTitulo();
	}

	private void definirLargura() {
		int porcentagem = Util.getInt(txtDefinirLargura.getText(), Preferencias.getPorcHorizontalLocalForm());
		formulario.definirLarguraEmPorcentagem(porcentagem);
		Preferencias.setPorcHorizontalLocalForm(porcentagem);
	}

	private void definirAltura() {
		int porcentagem = Util.getInt(txtDefinirAltura.getText(), Preferencias.getPorcVerticalLocalForm());
		formulario.definirAlturaEmPorcentagem(porcentagem);
		Preferencias.setPorcVerticalLocalForm(porcentagem);
	}

	private Label criarLabelTituloRotulo(String rotulo, int x, int y) {
		return criarLabelTitulo(FormularioMensagens.getString(rotulo, x, y), false);
	}

	private Label criarLabelTituloRotulo(String rotulo) {
		return criarLabelTitulo(FormularioMensagens.getString(rotulo), false);
	}

	private Label criarLabelTitulo(String rotulo, boolean chaveRotulo) {
		Label label = new Label(rotulo, chaveRotulo);
		label.setHorizontalAlignment(SwingConstantes.CENTER);
		return label;
	}

	private Label criarLabelTitulo(String rotulo) {
		return criarLabelTitulo(rotulo, true);
	}

	private Label criarLabel(String chaveRotulo) {
		return new Label(FormularioMensagens.getString(chaveRotulo), false);
	}

	private class PainelMonitorPreferencial extends Panel {
		private Button buttonIdentificarEste = new Button("label.idt_este_monitor");

		private Button buttonMntPreferencial = new Button("label.mnt_preferencial");
		private Button buttonNaoPreferencial = new Button("label.nao_preferencial");
		private Button buttonMovPreferencial = new Button("label.mov_preferencial");

		private Button buttonNaoPrefFormular = new Button("label.nao_pref_formula");
		private Button buttonMovPrefFormular = new Button("label.mov_pref_formula");
		private static final long serialVersionUID = 1L;

		private PainelMonitorPreferencial(String pref, String form) {
			Muro muro = new Muro();
			muro.camada(buttonIdentificarEste);
			muro.camada(buttonMntPreferencial, buttonNaoPreferencial, buttonMovPreferencial);
			muro.camada(buttonNaoPrefFormular, buttonMovPrefFormular);
			add(BorderLayout.CENTER, muro);

			buttonIdentificarEste.addActionListener(e -> identificarEsteMonitor());

			buttonMntPreferencial.addActionListener(e -> salvarMonitorComoPreferencial());
			buttonNaoPreferencial.addActionListener(e -> formulario.excluirMonitorComoPreferencial());
			buttonMovPreferencial.addActionListener(e -> moverParaMonitorPreferencial());

			buttonNaoPrefFormular.addActionListener(e -> formulario.excluirMonitorFormComoPreferencial());
			buttonMovPrefFormular.addActionListener(e -> moverParaMonitorFormPreferencial());

			buttonMovPreferencial.setEnabled(!Util.isEmpty(pref));
			buttonMovPreferencial.setTag(pref);
			if (!Util.isEmpty(pref)) {
				buttonNaoPreferencial.setText(buttonNaoPreferencial.getText() + "[" + pref + "]");
			}

			buttonMovPrefFormular.setEnabled(!Util.isEmpty(form));
			buttonMovPrefFormular.setTag(form);
			if (!Util.isEmpty(form)) {
				buttonNaoPrefFormular.setText(buttonNaoPrefFormular.getText() + "[" + form + "]");
			}
		}

		private void identificarEsteMonitor() {
			GraphicsDevice device = getGraphicsConfiguration().getDevice();
			String string = Main.getStringGCId(device);
			buttonIdentificarEste.setText(string);
		}

		private void salvarMonitorComoPreferencial() {
			String string = formulario.salvarMonitorComoPreferencial();
			buttonMntPreferencial.setText(Mensagens.getString("label.mnt_preferencial") + "[" + string + "]");
		}

		private void moverParaMonitorPreferencial() {
			int[] xy = getXY(buttonMovPreferencial.getTag());
			String string = Main.getFormLocationDeltaX();
			if (string != null) {
				xy[0] += Integer.parseInt(string);
			}
			formulario.setLocation(xy[0], xy[1]);
		}

		private void moverParaMonitorFormPreferencial() {
			int[] xy = getXY(buttonMovPrefFormular.getTag());
			formulario.setLocation(xy[0], xy[1]);
		}

		private int[] getXY(String string) {
			String[] array = string.split(",");
			return new int[] { Integer.parseInt(array[0]), Integer.parseInt(array[1]) };
		}
	}

	private class NomeValor {
		private static final byte POSICAO_ABA = 1;
		private final String nome;
		private final int valor;
		private final int tipo;

		private NomeValor(String chave, int valor, int tipo) {
			this.nome = Mensagens.getString(chave);
			this.valor = valor;
			this.tipo = tipo;
		}
	}

	private PanelCenter criarPainelGrupo(NomeValor[] nomeValores, int padrao) {
		PanelCenter panel = new PanelCenter();
		ButtonGrupo grupo = new ButtonGrupo();
		for (int i = 0; i < nomeValores.length; i++) {
			RadioPosicao radio = new RadioPosicao(nomeValores[i]);
			radio.setSelected(radio.nomeValor.valor == padrao);
			radio.setMargin(new Insets(5, 10, 5, 5));
			panel.add(radio);
			grupo.add(radio);
		}
		return panel;
	}

	private class RadioPosicao extends RadioButton {
		private static final long serialVersionUID = 1L;
		private final transient NomeValor nomeValor;

		private RadioPosicao(NomeValor nomeValor) {
			super(nomeValor.nome);
			this.nomeValor = nomeValor;
			addActionListener(e -> {
				if (nomeValor.tipo == NomeValor.POSICAO_ABA) {
					Preferencias.setPosicaoAbaFichario(nomeValor.valor);
					formulario.setTabPlacement(Preferencias.getPosicaoAbaFichario());
				}
			});
		}
	}

	@Override
	protected List<Atalho> getAtalhos() {
		String editor = "Editor";
		List<Atalho> atalhos = new ArrayList<>();
		String formulario = FormularioMensagens.getString("label.formulario");
		atalhos.add(Atalho.ctrl('Q', FormularioMensagens.getString("label.excluir_pagina"), formulario));
		atalhos.add(Atalho.ctrl('F', FormularioMensagens.getString("label.pesquisar"), editor));
		atalhos.add(Atalho.ctrl('S', FormularioMensagens.getString("label.salvar_conteudo"), editor));
		atalhos.add(Atalho.ctrl('B', FormularioMensagens.getString("label.baixar_conteudo"), editor));
		atalhos.add(Atalho.ctrl("UP", FormularioMensagens.getString("label.aumentar_fonte"), editor));
		atalhos.add(Atalho.ctrl("DOWN", FormularioMensagens.getString("label.diminuir_fonte"), editor));
		return atalhos;
	}
}