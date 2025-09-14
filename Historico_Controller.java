package controller;

import javax.swing.JOptionPane;
import Pilha_Matheus.Pilha;

public class Historico_Controller {

	public Historico_Controller() {
		super();
	}
	
	public void verificarEndereco(Pilha historico) {
		String end = JOptionPane.showInputDialog("Digite o endereço do site: ");
		if (end.startsWith("http://")){
			String vetor[] = end.split("/");
			if (vetor.length > 2 && vetor[2].startsWith("www")){
				String vetor2[] = vetor[vetor.length - 1].split("\\.");
				if (vetor[2].contains(".com") || vetor[2].contains(".co")){
					inserirEndereco(historico, end);
				}
			}
		}
	}
	
	public void inserirEndereco(Pilha p, String end) {
		p.Push(end);
		try {
			System.out.println(p.Top());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void removerEndereco (Pilha p) throws Exception {
		if (!p.isEmpty()) {
			p.Pop();
		}
		else {
			throw new Exception("Historico esta vazio");
		}
	}
	
	public void ultimoEndereco(Pilha p) throws Exception {
		if (!p.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Último endereço acessado:\n\n" +p.Top());
		}
		else {
			throw new Exception("Historico esta vazio");
		}
	}
	
	

}
