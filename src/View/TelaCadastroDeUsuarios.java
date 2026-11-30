package View;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

import Controller.UsuarioController;
import Model.Usuario;
import net.miginfocom.swing.MigLayout;

public class TelaCadastroDeUsuarios extends JFrame {

	private static final long serialVersionUID = 1L;

	// Cores da tela
	private static final Color COR_FUNDO = new Color(214, 234, 248);
	private static final Color COR_TEXTO = new Color(21, 67, 96);
	private static final Color COR_BOTAO = new Color(41, 128, 185);

	private UsuarioController controller;
	private String caminhoFoto = "", caminhoBanner = "";

	private JPanel contentPane;
	private JLabel lblFoto, lblBanner;
	private JTextField txtNome, txtEmail;
	private JTextArea txtBio;
	private JRadioButton rbMasc, rbFem, rbOutro;
	private JComboBox<String> cbCurso, cbFase;
	private JTable tabela;
	private DefaultTableModel modeloTabela;

	public TelaCadastroDeUsuarios() {
		controller = new UsuarioController(this);

		setTitle("Cadastro de Usuários");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 680, 780);

		contentPane = new JPanel();
		contentPane.setBackground(COR_FUNDO);
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(new MigLayout("", "[right][grow,fill][]", ""));

		// Foto
		JLabel lblFotoTxt = new JLabel("Foto de Perfil (Opcional):");
		estilizarRotulo(lblFotoTxt);
		contentPane.add(lblFotoTxt);

		lblFoto = new JLabel("Sem foto", SwingConstants.CENTER);
		lblFoto.setForeground(COR_TEXTO);
		lblFoto.setBorder(BorderFactory.createLineBorder(COR_TEXTO));
		contentPane.add(lblFoto, "width 100!, height 100!");

		JButton btnFoto = new JButton("Carregar Imagem");
		estilizarBotao(btnFoto);
		btnFoto.addActionListener(e -> {
			String c = escolherImagem();
			if (c != null) {
				caminhoFoto = c;
				mostrarImagem(lblFoto, caminhoFoto, 100, 100);
			}
		});
		contentPane.add(btnFoto, "wrap");

		// Banner
		JLabel lblBannerTxt = new JLabel("Banner (Opcional):");
		estilizarRotulo(lblBannerTxt);
		contentPane.add(lblBannerTxt);

		lblBanner = new JLabel("Sem banner", SwingConstants.CENTER);
		lblBanner.setForeground(COR_TEXTO);
		lblBanner.setBorder(BorderFactory.createLineBorder(COR_TEXTO));
		contentPane.add(lblBanner, "width 300!, height 80!");

		JButton btnBanner = new JButton("Carregar Imagem");
		estilizarBotao(btnBanner);
		btnBanner.addActionListener(e -> {
			String c = escolherImagem();
			if (c != null) {
				caminhoBanner = c;
				mostrarImagem(lblBanner, caminhoBanner, 300, 80);
			}
		});
		contentPane.add(btnBanner, "wrap");

		// Nome
		JLabel lblNomeTxt = new JLabel("Nome:");
		estilizarRotulo(lblNomeTxt);
		contentPane.add(lblNomeTxt);
		txtNome = new JTextField();
		contentPane.add(txtNome, "span 2, wrap");

		// E-mail
		JLabel lblEmailTxt = new JLabel("E-mail:");
		estilizarRotulo(lblEmailTxt);
		contentPane.add(lblEmailTxt);
		txtEmail = new JTextField();
		contentPane.add(txtEmail, "span 2, wrap");

		// Biografia
		JLabel lblBioTxt = new JLabel("Biografia:");
		estilizarRotulo(lblBioTxt);
		contentPane.add(lblBioTxt, "aligny top");
		txtBio = new JTextArea(3, 20);
		txtBio.setLineWrap(true);
		txtBio.setWrapStyleWord(true);
		contentPane.add(new JScrollPane(txtBio), "span 2, height 70!, wrap");

		// Gênero
		JLabel lblGeneroTxt = new JLabel("Gênero:");
		estilizarRotulo(lblGeneroTxt);
		contentPane.add(lblGeneroTxt);

		JPanel painelGenero = new JPanel();
		painelGenero.setBackground(COR_FUNDO);
		rbMasc = new JRadioButton("Masculino");
		rbFem = new JRadioButton("Feminino");
		rbOutro = new JRadioButton("Outro");
		estilizarRadio(rbMasc);
		estilizarRadio(rbFem);
		estilizarRadio(rbOutro);
		ButtonGroup grupo = new ButtonGroup();
		grupo.add(rbMasc);
		grupo.add(rbFem);
		grupo.add(rbOutro);
		painelGenero.add(rbMasc);
		painelGenero.add(rbFem);
		painelGenero.add(rbOutro);
		contentPane.add(painelGenero, "span 2, wrap");

		// Curso
		JLabel lblCursoTxt = new JLabel("Curso:");
		estilizarRotulo(lblCursoTxt);
		contentPane.add(lblCursoTxt);
		cbCurso = new JComboBox<>(new String[] { "Informática", "Química", "Têxtil", "Mecânica" });
		contentPane.add(cbCurso, "span 2, wrap");

		// Fase
		JLabel lblFaseTxt = new JLabel("Fase:");
		estilizarRotulo(lblFaseTxt);
		contentPane.add(lblFaseTxt);
		cbFase = new JComboBox<>(new String[] { "1ª fase", "2ª fase", "3ª fase", "4ª fase", "5ª fase", "6ª fase" });
		contentPane.add(cbFase, "span 2, wrap");

		// Botões
		JPanel painelBotoes = new JPanel();
		painelBotoes.setBackground(COR_FUNDO);

		JButton btnGravar = new JButton("Gravar");
		JButton btnEditar = new JButton("Editar");
		JButton btnApagar = new JButton("Apagar");
		JButton btnLimpar = new JButton("Limpar");
		estilizarBotao(btnGravar);
		estilizarBotao(btnEditar);
		estilizarBotao(btnApagar);
		estilizarBotao(btnLimpar);
		painelBotoes.add(btnGravar);
		painelBotoes.add(btnEditar);
		painelBotoes.add(btnApagar);
		painelBotoes.add(btnLimpar);
		contentPane.add(painelBotoes, "span 3, center, wrap");

		// Tabela
		modeloTabela = new DefaultTableModel(new String[] { "Nome", "E-mail", "Gênero", "Curso", "Fase" }, 0) {
			private static final long serialVersionUID = 1L;
			public boolean isCellEditable(int r, int c) { return false; }
		};
		tabela = new JTable(modeloTabela);
		tabela.getTableHeader().setBackground(COR_BOTAO);
		tabela.getTableHeader().setForeground(Color.WHITE);
		contentPane.add(new JScrollPane(tabela), "span 3, grow, height 160!");

		// Os botões só chamam o Controller
		btnGravar.addActionListener(e -> controller.gravar());
		btnEditar.addActionListener(e -> controller.editar());
		btnApagar.addActionListener(e -> controller.apagar());
		btnLimpar.addActionListener(e -> controller.limpar());
	}
	// ---------- Métodos que o Controller usa para falar com a tela ----------

	public Usuario lerFormulario() {
		String genero = null;
		if (rbMasc.isSelected()) genero = "Masculino";
		else if (rbFem.isSelected()) genero = "Feminino";
		else if (rbOutro.isSelected()) genero = "Outro";

		return new Usuario(txtNome.getText(), txtEmail.getText(), txtBio.getText(), genero,
				(String) cbCurso.getSelectedItem(), (String) cbFase.getSelectedItem(),
				caminhoFoto, caminhoBanner);
	}

	public void preencherFormulario(Usuario u) {
		txtNome.setText(u.getNome());
		txtEmail.setText(u.getEmail());
		txtBio.setText(u.getBiografia());
		rbMasc.setSelected(u.getGenero().equals("Masculino"));
		rbFem.setSelected(u.getGenero().equals("Feminino"));
		rbOutro.setSelected(u.getGenero().equals("Outro"));
		cbCurso.setSelectedItem(u.getCurso());
		cbFase.setSelectedItem(u.getFase());
		caminhoFoto = u.getCaminhoFoto();
		caminhoBanner = u.getCaminhoBanner();
		mostrarImagem(lblFoto, caminhoFoto, 100, 100);
		mostrarImagem(lblBanner, caminhoBanner, 300, 80);
	}

	public void limparFormulario() {
		txtNome.setText("");
		txtEmail.setText("");
		txtBio.setText("");
		rbMasc.setSelected(false);
		rbFem.setSelected(false);
		rbOutro.setSelected(false);
		cbCurso.setSelectedIndex(0);
		cbFase.setSelectedIndex(0);
		caminhoFoto = "";
		caminhoBanner = "";
		mostrarImagem(lblFoto, "", 100, 100);
		mostrarImagem(lblBanner, "", 300, 80);
		setTitle("Cadastro de Usuários");
		tabela.clearSelection();
	}

	public void atualizarTabela(List<Usuario> usuarios) {
		modeloTabela.setRowCount(0);
		for (Usuario u : usuarios) {
			modeloTabela.addRow(new Object[] { u.getNome(), u.getEmail(), u.getGenero(), u.getCurso(), u.getFase() });
		}
	}

	public int getLinhaSelecionada() {
		return tabela.getSelectedRow();
	}

	public void setModoEdicao() {
		setTitle("Cadastro de Usuários - Editando");
	}

	public void mostrarMensagem(String texto) {
		JOptionPane.showMessageDialog(this, texto);
	}

	public void mostrarAviso(String texto) {
		JOptionPane.showMessageDialog(this, texto, "Atenção", JOptionPane.WARNING_MESSAGE);
	}

	public boolean confirmar(String titulo, String texto) {
		int op = JOptionPane.showConfirmDialog(this, texto, titulo, JOptionPane.YES_NO_OPTION);
		return op == JOptionPane.YES_OPTION;
	}

	// ---------- Métodos auxiliares da própria tela ----------

	private void estilizarRotulo(JLabel l) {
		l.setForeground(COR_TEXTO);
	}

	private void estilizarBotao(JButton b) {
		b.setBackground(COR_BOTAO);
		b.setForeground(Color.WHITE);
		b.setFocusPainted(false);
	}

	private void estilizarRadio(JRadioButton rb) {
		rb.setOpaque(false);
		rb.setForeground(COR_TEXTO);
	}

	// Abre o seletor e devolve o caminho da imagem (ou null se cancelar)
	private String escolherImagem() {
		JFileChooser seletor = new JFileChooser();
		seletor.setFileFilter(new FileNameExtensionFilter("Imagens (JPG, PNG)", "jpg", "jpeg", "png"));
		if (seletor.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
			return seletor.getSelectedFile().getAbsolutePath();
		}
		return null;
	}

	// Mostra a imagem redimensionada no label (ou o texto padrão se não tiver imagem)
	private void mostrarImagem(JLabel label, String caminho, int largura, int altura) {
		if (caminho == null || caminho.isEmpty()) {
			label.setIcon(null);
			label.setText(label == lblFoto ? "Sem foto" : "Sem banner");
			return;
		}
		try {
			BufferedImage img = ImageIO.read(new File(caminho));
			Image ajustada = img.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
			label.setText("");
			label.setIcon(new ImageIcon(ajustada));
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "Erro ao abrir a imagem: " + ex.getMessage());
		}
	}
}