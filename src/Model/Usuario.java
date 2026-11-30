package Model;

public class Usuario {
	private String nome, email, biografia, genero, curso, fase;
	private String caminhoFoto, caminhoBanner;

	public Usuario(String nome, String email, String biografia, String genero,
			String curso, String fase, String caminhoFoto, String caminhoBanner) {
		this.nome = nome;
		this.email = email;
		this.biografia = biografia;
		this.genero = genero;
		this.curso = curso;
		this.fase = fase;
		this.caminhoFoto = caminhoFoto;
		this.caminhoBanner = caminhoBanner;
	}

	public String getNome() { return nome; }
	public String getEmail() { return email; }
	public String getBiografia() { return biografia; }
	public String getGenero() { return genero; }
	public String getCurso() { return curso; }
	public String getFase() { return fase; }
	public String getCaminhoFoto() { return caminhoFoto; }
	public String getCaminhoBanner() { return caminhoBanner; }
}