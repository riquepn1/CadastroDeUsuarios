package Model;

import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositorio {
	private List<Usuario> usuarios = new ArrayList<>();

	public void adicionar(Usuario u) { usuarios.add(u); }

	public void atualizar(int indice, Usuario u) { usuarios.set(indice, u); }

	public void remover(int indice) { usuarios.remove(indice); }

	public Usuario buscar(int indice) { return usuarios.get(indice); }

	public List<Usuario> listar() { return usuarios; }
}