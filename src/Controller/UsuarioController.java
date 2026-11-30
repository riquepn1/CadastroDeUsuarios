package Controller;

import Model.Usuario;
import Model.UsuarioRepositorio;
import Model.UsuarioRepositorio;
import View.TelaCadastroDeUsuarios;

public class UsuarioController {

	private UsuarioRepositorio repositorio = new UsuarioRepositorio();
	private TelaCadastroDeUsuarios view;
	private int indiceEditando = -1; // -1 = cadastrando novo

	public UsuarioController(TelaCadastroDeUsuarios view) {
		this.view = view;
	}

	// Retorna a mensagem de erro, ou null se estiver tudo certo
	private String validar(Usuario u) {
		if (u.getNome().trim().isEmpty()) return "Preencha o nome.";
		if (u.getEmail().trim().isEmpty()) return "Preencha o e-mail.";
		if (u.getGenero() == null) return "Selecione o gênero.";
		return null;
	}

	public void gravar() {
		Usuario u = view.lerFormulario();
		String erro = validar(u);
		if (erro != null) {
			view.mostrarAviso(erro);
			return;
		}
		if (!view.confirmar("Confirmar", "Deseja gravar este usuário?")) return;

		if (indiceEditando == -1) repositorio.adicionar(u);
		else repositorio.atualizar(indiceEditando, u);

		view.atualizarTabela(repositorio.listar());
		limpar();
		view.mostrarMensagem("Usuário gravado com sucesso!");
	}

	public void editar() {
		int linha = view.getLinhaSelecionada();
		if (linha == -1) {
			view.mostrarAviso("Selecione um usuário na tabela para editar.");
			return;
		}
		view.preencherFormulario(repositorio.buscar(linha));
		indiceEditando = linha;
		view.setModoEdicao();
		view.mostrarMensagem("Altere os dados e clique em Gravar para salvar.");
	}

	public void apagar() {
		int linha = view.getLinhaSelecionada();
		if (linha == -1) {
			view.mostrarAviso("Selecione um usuário na tabela para apagar.");
			return;
		}
		if (!view.confirmar("Confirmar exclusão", "Tem certeza que deseja apagar este usuário?")) return;

		repositorio.remover(linha);
		view.atualizarTabela(repositorio.listar());
		limpar();
		view.mostrarMensagem("Usuário apagado com sucesso!");
	}

	public void limpar() {
		indiceEditando = -1;
		view.limparFormulario();
	}
}