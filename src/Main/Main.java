package Main;

import java.awt.EventQueue;

import View.TelaCadastroDeUsuarios;

public class Main {

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				TelaCadastroDeUsuarios tela = new TelaCadastroDeUsuarios();
				tela.setLocationRelativeTo(null); // centraliza a janela na tela
				tela.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}
}