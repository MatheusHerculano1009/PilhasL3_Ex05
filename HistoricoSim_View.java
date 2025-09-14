package view;

import Pilha_Matheus.Pilha;
import javax.swing.JOptionPane;
import controller.Historico_Controller;

public class HistoricoSim_View {

	public static void main(String[] args) {
		
		Pilha historico = new Pilha();
		Historico_Controller h = new Historico_Controller();
		
		int opcao = 0;
		while (opcao != 9) {
			opcao = Integer.parseInt(JOptionPane.showInputDialog("MENU HISTÓRICO\n\n1 - Inserir endereço;\n2 - Remover endereço;\n3 - Último visitado\n9 - Encerrar"));
			switch (opcao) {
				case 1:
					h.verificarEndereco(historico);
					break;
				case 2: 
					try {
						h.removerEndereco(historico);
					} catch (Exception e) {
						e.printStackTrace();
					}
					break;
				case 3:
					try {
						h.ultimoEndereco(historico);
					} catch (Exception e) {
						e.printStackTrace();
					}
					break;
				case 9: JOptionPane.showMessageDialog(null, "Encerrando...");
					break;
				default: JOptionPane.showMessageDialog(null, "Opção inválida!");
			}

		}
		
	}
	
}


