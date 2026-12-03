package br.com.persist.plugins.objeto;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;

import br.com.persist.abstrato.AbstratoConfiguracao;
import br.com.persist.abstrato.Atalho;
import br.com.persist.assistencia.Mensagens;
import br.com.persist.assistencia.Muro;
import br.com.persist.assistencia.SwingConstantes;
import br.com.persist.componente.ButtonGrupo;
import br.com.persist.componente.CheckBox;
import br.com.persist.componente.ColorChooser;
import br.com.persist.componente.ComboBox;
import br.com.persist.componente.Label;
import br.com.persist.componente.Panel;
import br.com.persist.componente.PanelCenter;
import br.com.persist.componente.RadioButton;
import br.com.persist.formulario.Formulario;

public class ObjetoConfiguracao extends AbstratoConfiguracao {
	private final ComboBox<String> cmbNivelTransparencia = new ComboBox<>(ObjetoConstantes.NIVEIS_TRANSPARENCIA_FORM);
	private final CheckBox chkMouseWheelTitleFormInternalTopDown = new CheckBox(
			ObjetoMensagens.getString("label.mouseWheelTitleFormInternalTopDown"), false);
	private final CheckBox chkExibirTotalColunasTabela = new CheckBox(
			ObjetoMensagens.getString("label.exibirTotalColunasTabelaTitle"), false);
	private final CheckBox chkExibirConteudoBlob = new CheckBox(ObjetoMensagens.getString("label.exibirConteudoBlob"),
			false);
	private final CheckBox chkHabitEsquemaTabelaAlter = new CheckBox(
			ObjetoMensagens.getString("label.habilitadoEsquemaTabelaAlter"), false);
	private final CheckBox chkHabitInnerJoinsObj = new CheckBox(
			ObjetoMensagens.getString("label.habilitadoInnerJoinsObjeto"), false);
	private final CheckBox chkPesquisaFormInternalLazy = new CheckBox(
			ObjetoMensagens.getString("label.pesquisaFormInternalLazy"), false);
	private final CheckBox chkAtivarAbrirAutoDestac = new CheckBox(
			ObjetoMensagens.getString("label.abrir_auto_destacado"), false);
	private final CheckBox chkAtivarAbrirAuto = new CheckBox(ObjetoMensagens.getString("label.ativar_abrir_auto"),
			false);
	private final CheckBox chkTentarMostrarColunaDestacada = new CheckBox(
			ObjetoMensagens.getString("label.tentar_mostrar_coluna_destac"), false);
	private final CheckBox chkMoverTopoFormOrigemPesquisa = new CheckBox(
			ObjetoMensagens.getString("label.mover_topo_form_origem_pesquisa"), false);
	private final ButtonGrupo grupoTiposDestacForm = new ButtonGrupo();
	private final ButtonGrupo grupoTiposContainer = new ButtonGrupo();
	private final transient NomeValor[] intervalosCompara = { new NomeValor("label.1", 1, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.3", 3, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.5", 5, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.10", 10, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.30", 30, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.50", 50, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.100", 100, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.200", 200, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.300", 300, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.500", 500, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.1000", 1000, NomeValor.INTERVALO_COMPARA),
			new NomeValor("label.2000", 2000, NomeValor.INTERVALO_COMPARA) };
	private final transient NomeValor[] intervalos = { new NomeValor("label.1000", 1000, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.5000", 5000, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.7500", 7500, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.10000", 10000, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.15000", 15000, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.20000", 20000, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.30000", 30000, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.40000", 40000, NomeValor.INTERVALO_AUTO),
			new NomeValor("label.60000", 60000, NomeValor.INTERVALO_AUTO) };
	private final transient NomeValor[] destacForm = {
			new NomeValor("label.visibilidade", ObjetoConstantes.TIPO_DESTAC_FORM_VISIBILIDADE, NomeValor.DESTAC_FORM),
			new NomeValor("label.cor_fundo", ObjetoConstantes.TIPO_DESTAC_FORM_COR_FUNDO, NomeValor.DESTAC_FORM),
			new NomeValor("label.titulo", ObjetoConstantes.TIPO_DESTAC_FORM_TITULO, NomeValor.DESTAC_FORM) };
	private final transient NomeValor[] destacados = {
			new NomeValor("label.formulario", ObjetoConstantes.TIPO_CONTAINER_FORMULARIO, NomeValor.DESTACADOS),
			new NomeValor("label.fichario", ObjetoConstantes.TIPO_CONTAINER_FICHARIO, NomeValor.DESTACADOS),
			new NomeValor("label.dialogo", ObjetoConstantes.TIPO_CONTAINER_DIALOGO, NomeValor.DESTACADOS),
			new NomeValor("label.desktop", ObjetoConstantes.TIPO_CONTAINER_DESKTOP, NomeValor.DESTACADOS) };
	private static final long serialVersionUID = 1L;

	public ObjetoConfiguracao(Formulario formulario) {
		super(formulario, ObjetoMensagens.getString("label.plugin_objeto"));
		montarLayout();
		configurar();
	}

	private void montarLayout() {
		PanelCenter panelIntervalosCompara = criarPainelGrupo(intervalosCompara,
				ObjetoPreferencia.getIntervaloComparacao());
		PanelCenter panelDestacForm = criarPainelGrupoDestacForm(destacForm,
				ObjetoPreferencia.getTipoDestaqueFormulario());
		PanelCenter panelDestacados = criarPainelGrupoDestac(destacados,
				ObjetoPreferencia.getTipoContainerPesquisaAuto());
		PanelCenter panelIntervalos = criarPainelGrupo(intervalos, ObjetoPreferencia.getIntervaloPesquisaAuto());

		chkMouseWheelTitleFormInternalTopDown.setSelected(ObjetoPreferencia.isMouseWheelTitleFormInternalTopDown());
		cmbNivelTransparencia.setSelectedItem(String.valueOf(ObjetoPreferencia.getNivelTransparencia()));
		chkTentarMostrarColunaDestacada.setSelected(ObjetoPreferencia.isTentarMostrarColunaDestacada());
		chkMoverTopoFormOrigemPesquisa.setSelected(ObjetoPreferencia.isMoverTopoFormOrigemPesquisa());
		chkHabitEsquemaTabelaAlter.setSelected(ObjetoPreferencia.isHabilitadoEsquemaTabelaAlter());
		chkExibirTotalColunasTabela.setSelected(ObjetoPreferencia.isExibirTotalColunasTabela());
		chkPesquisaFormInternalLazy.setSelected(ObjetoPreferencia.isPesquisaFormInternalLazy());
		chkHabitInnerJoinsObj.setSelected(ObjetoPreferencia.isHabilitadoInnerJoinsObjeto());
		chkAtivarAbrirAutoDestac.setSelected(ObjetoPreferencia.isAbrirAutoDestacado());
		chkExibirConteudoBlob.setSelected(ObjetoPreferencia.isExibirConteudoBlob());
		chkAtivarAbrirAuto.setSelected(ObjetoPreferencia.isAbrirAuto());

		Muro muro = new Muro();
		Label tituloDestacForm = criarLabelTitulo("label.tipo_destaque_formulario_pesquisado");
		Label tituloIntervaloCompara = criarLabelTitulo("label.intervalo_comparacao_titulo");
		Label tituloDestacado = criarLabelTitulo("label.tipo_container_pesquisa_auto");
		Label tituloIntervalo = criarLabelTitulo("label.intervalo_pesquisa_auto");
		muro.camada(Muro.panelGridBorderBottom(tituloIntervalo, panelIntervalos));
		muro.camada(Muro.panelGridBorderBottom(tituloIntervaloCompara, panelIntervalosCompara,
				criarLabelTitulo("label.titulo_cor_total_recente"), new PainelCorTotalRecente(),
				chkPesquisaFormInternalLazy, chkExibirTotalColunasTabela, chkMoverTopoFormOrigemPesquisa,
				chkHabitEsquemaTabelaAlter, chkHabitInnerJoinsObj, chkMouseWheelTitleFormInternalTopDown,
				chkTentarMostrarColunaDestacada, chkExibirConteudoBlob));
		muro.camada(Muro.panelGrid(chkAtivarAbrirAuto, chkAtivarAbrirAutoDestac, tituloDestacado, panelDestacados,
				tituloDestacForm, panelDestacForm));
		muro.camada(Muro
				.panelGridBorderTop(new PanelCenter(criarLabel("label.nivel_transparencia"), cmbNivelTransparencia)));
		Insets insets = new Insets(5, 10, 5, 5);
		chkAtivarAbrirAutoDestac.setMargin(insets);
		muro.camada(getPanelAtalhos(200));
		add(BorderLayout.CENTER, muro);
	}

	private PanelCenter criarPainelGrupoDestacForm(NomeValor[] nomeValores, int padrao) {
		PanelCenter panel = new PanelCenter();
		for (int i = 0; i < nomeValores.length; i++) {
			RadioPosicao radio = new RadioPosicao(nomeValores[i]);
			radio.setSelected(radio.nomeValor.valor == padrao);
			radio.setMargin(new Insets(5, 10, 5, 5));
			panel.add(radio);
			grupoTiposDestacForm.add(radio);
		}
		return panel;
	}

	private PanelCenter criarPainelGrupoDestac(NomeValor[] nomeValores, int padrao) {
		PanelCenter panel = new PanelCenter();
		for (int i = 0; i < nomeValores.length; i++) {
			RadioPosicao radio = new RadioPosicao(nomeValores[i]);
			radio.setSelected(radio.nomeValor.valor == padrao);
			radio.setMargin(new Insets(5, 10, 5, 5));
			panel.add(radio);
			grupoTiposContainer.add(radio);
		}
		return panel;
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

	private void configurar() {
		chkMoverTopoFormOrigemPesquisa.addActionListener(
				e -> ObjetoPreferencia.setMoverTopoFormOrigemPesquisa(chkMoverTopoFormOrigemPesquisa.isSelected()));
		chkTentarMostrarColunaDestacada.addActionListener(
				e -> ObjetoPreferencia.setTentarMostrarColunaDestacada(chkTentarMostrarColunaDestacada.isSelected()));
		chkHabitEsquemaTabelaAlter.addActionListener(
				e -> ObjetoPreferencia.setHabilitadoEsquemaTabelaAlter(chkHabitEsquemaTabelaAlter.isSelected()));
		chkExibirTotalColunasTabela.addActionListener(
				e -> ObjetoPreferencia.setExibirTotalColunasTabela(chkExibirTotalColunasTabela.isSelected()));
		chkExibirConteudoBlob
				.addActionListener(e -> ObjetoPreferencia.setExibirConteudoBlob(chkExibirConteudoBlob.isSelected()));
		chkPesquisaFormInternalLazy.addActionListener(
				e -> ObjetoPreferencia.setPesquisaFormInternalLazy(chkPesquisaFormInternalLazy.isSelected()));
		chkMouseWheelTitleFormInternalTopDown.addActionListener(e -> ObjetoPreferencia
				.setMouseWheelTitleFormInternalTopDown(chkMouseWheelTitleFormInternalTopDown.isSelected()));
		chkHabitInnerJoinsObj.addActionListener(
				e -> ObjetoPreferencia.setHabilitadoInnerJoinsObjeto(chkHabitInnerJoinsObj.isSelected()));
		chkAtivarAbrirAutoDestac.addActionListener(e -> {
			ObjetoPreferencia.setAbrirAutoDestacado(chkAtivarAbrirAutoDestac.isSelected());
			checkPesquisa();
		});
		chkAtivarAbrirAuto.addActionListener(e -> {
			ObjetoPreferencia.setAbrirAuto(chkAtivarAbrirAuto.isSelected());
			checkPesquisa();
		});
		cmbNivelTransparencia.addItemListener(e -> {
			if (ItemEvent.SELECTED == e.getStateChange()) {
				float nivel = Float.parseFloat(cmbNivelTransparencia.getSelectedItem().toString());
				ObjetoPreferencia.setNivelTransparencia(nivel);
				Map<String, Object> args = new HashMap<>();
				args.put(ObjetoEvento.NIVEL_TRANSPARENCIA_FORMULARIO, ObjetoPreferencia.getNivelTransparencia());
				formulario.processar(args);
			}
		});
	}

	private Label criarLabelTitulo(String chaveRotulo) {
		Label label = new Label(ObjetoMensagens.getString(chaveRotulo), false);
		label.setHorizontalAlignment(SwingConstantes.CENTER);
		return label;
	}

	public Label criarLabel(String chaveRotulo) {
		return new Label(ObjetoMensagens.getString(chaveRotulo), false);
	}

	private class NomeValor {
		private static final byte INTERVALO_COMPARA = 5;
		private static final byte INTERVALO_AUTO = 2;
		private static final byte DESTAC_FORM = 6;
		private static final byte DESTACADOS = 3;
		private final String nome;
		private final int valor;
		private final int tipo;

		private NomeValor(String chave, int valor, int tipo) {
			this.nome = Mensagens.getString(chave);
			this.valor = valor;
			this.tipo = tipo;
		}
	}

	private class RadioPosicao extends RadioButton {
		private static final long serialVersionUID = 1L;
		private final transient NomeValor nomeValor;

		private RadioPosicao(NomeValor nomeValor) {
			super(nomeValor.nome);
			this.nomeValor = nomeValor;
			addActionListener(e -> {
				if (nomeValor.tipo == NomeValor.INTERVALO_AUTO) {
					ObjetoPreferencia.setIntervaloPesquisaAuto(nomeValor.valor);
				} else if (nomeValor.tipo == NomeValor.INTERVALO_COMPARA) {
					ObjetoPreferencia.setIntervaloComparacao(nomeValor.valor);
				} else if (nomeValor.tipo == NomeValor.DESTACADOS) {
					ObjetoPreferencia.setTipoContainerPesquisaAuto(nomeValor.valor);
				} else if (nomeValor.tipo == NomeValor.DESTAC_FORM) {
					ObjetoPreferencia.setTipoDestaqueFormulario(nomeValor.valor);
				}
			});
		}
	}

	private void checkPesquisa() {
		chkAtivarAbrirAutoDestac.setEnabled(chkAtivarAbrirAuto.isSelected());
		if (!chkAtivarAbrirAuto.isSelected()) {
			chkAtivarAbrirAutoDestac.setSelected(false);
		}
		boolean habilitado = chkAtivarAbrirAuto.isSelected() && !chkAtivarAbrirAutoDestac.isSelected();
		Enumeration<AbstractButton> elements = grupoTiposContainer.getElements();
		while (elements.hasMoreElements()) {
			elements.nextElement().setEnabled(habilitado);
		}
	}

	private class PainelCorTotalRecente extends Panel {
		private Label labelAntesProcessar = new Label(ObjetoMensagens.getString("label.cor_antes_processar"), false);
		private Label labelBuscarTotal = new Label(ObjetoMensagens.getString("label.cor_total_atual"), false);
		private Label labelComparacao = new Label(ObjetoMensagens.getString("label.cor_comparacao"), false);
		private transient MouseInner mouseInner = new MouseInner();
		private static final long serialVersionUID = 1L;

		private PainelCorTotalRecente() {
			super(new GridLayout(0, 3));
			add(labelAntesProcessar);
			add(labelBuscarTotal);
			add(labelComparacao);
			labelAntesProcessar.setForeground(ObjetoPreferencia.getCorAntesTotalRecente());
			labelAntesProcessar.setBorder(BorderFactory.createLineBorder(Color.GRAY));
			labelBuscarTotal.setBorder(BorderFactory.createLineBorder(Color.GRAY));
			labelComparacao.setBorder(BorderFactory.createLineBorder(Color.GRAY));
			labelBuscarTotal.setForeground(ObjetoPreferencia.getCorTotalAtual());
			labelComparacao.setForeground(ObjetoPreferencia.getCorComparaRec());
			labelAntesProcessar.setHorizontalAlignment(SwingConstantes.CENTER);
			labelBuscarTotal.setHorizontalAlignment(SwingConstantes.CENTER);
			labelComparacao.setHorizontalAlignment(SwingConstantes.CENTER);
			labelAntesProcessar.addMouseListener(mouseInner);
			labelBuscarTotal.addMouseListener(mouseInner);
			labelComparacao.addMouseListener(mouseInner);
		}

		private class MouseInner extends MouseAdapter {
			@Override
			public void mouseClicked(MouseEvent e) {
				Label label = (Label) e.getSource();
				Color color = ColorChooser.showDialog(ObjetoConfiguracao.this, label.getText(), label.getForeground());
				if (color == null) {
					return;
				}
				label.setForeground(color);
				if (label == labelAntesProcessar) {
					ObjetoPreferencia.setCorAntesTotalRecente(color);
				} else if (label == labelBuscarTotal) {
					ObjetoPreferencia.setCorTotalAtual(color);
				} else if (label == labelComparacao) {
					ObjetoPreferencia.setCorComparaRec(color);
				}
			}
		}
	}

	@Override
	public void windowOpenedHandler(Window window) {
		checkPesquisa();
	}

	@Override
	public void dialogOpenedHandler(Dialog dialog) {
		checkPesquisa();
	}

	@Override
	public void adicionadoAoFichario() {
		checkPesquisa();
	}

	@Override
	protected List<Atalho> getAtalhos() {
		List<Atalho> atalhos = new ArrayList<>();
		String formulario = ObjetoMensagens.getString("label.formulario");
		String superficie = ObjetoMensagens.getString("label.superficie");
		String dialogoMacro = ObjetoMensagens.getString("label.dialogo_macro");
		atalhos.add(Atalho.ctrl('F', ObjetoMensagens.getString("label.abrir_no_formulario"), formulario));
		atalhos.add(Atalho.ctrl('A', ObjetoMensagens.getString("label.abrir_no_fichario"), formulario));
		atalhos.add(Atalho.ctrl('T', ObjetoMensagens.getString("label.ativar_thread"), superficie));
		atalhos.add(Atalho.ctrl('Y', ObjetoMensagens.getString("label.desativar_thread"), superficie));
		atalhos.add(Atalho.ctrl('N', ObjetoMensagens.getString("label.listar_macro"), superficie));
		atalhos.add(Atalho.ctrl('M', ObjetoMensagens.getString("label.executar_macro"), superficie));
		atalhos.add(Atalho.ctrl('D', ObjetoMensagens.getString("label.excluir_macro"), dialogoMacro));
		atalhos.add(Atalho.ctrl('X', ObjetoMensagens.getString("label.zoom_mais"), superficie));
		atalhos.add(Atalho.ctrl('Z', ObjetoMensagens.getString("label.zoom_menos"), superficie));
		atalhos.add(Atalho.ctrl('D', ObjetoMensagens.getString("label.excluir_objetos"), superficie));
		atalhos.add(Atalho.ctrl('S', ObjetoMensagens.getString("label.salvar_arquivo"), superficie));
		atalhos.add(Atalho.ctrl('C', ObjetoMensagens.getString("label.copiar"), superficie));
		atalhos.add(Atalho.ctrl('V', ObjetoMensagens.getString("label.colar"), superficie));
		atalhos.add(Atalho.ctrl("RIGHT", ObjetoMensagens.getString("label.mover_para_direita"), superficie));
		atalhos.add(Atalho.ctrl("LEFT", ObjetoMensagens.getString("label.mover_para_esquerda"), superficie));
		atalhos.add(Atalho.ctrl("UP", ObjetoMensagens.getString("label.mover_para_cima"), superficie));
		atalhos.add(Atalho.ctrl("DOWN", ObjetoMensagens.getString("label.mover_para_baixo"), superficie));
		atalhos.add(Atalho.shift("ENTER", ObjetoMensagens.getString("label.pesquisar"), "Input complemento"));
		return atalhos;
	}
}