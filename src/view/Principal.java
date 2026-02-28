/*
 * Exercicio de Recursividade, número de ocorrências de um número N em uma sequência
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package view;
import controller.AnaliseNumeroChaveController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		AnaliseNumeroChaveController ctrl = new AnaliseNumeroChaveController();
		
		int digito;
		int numero;
		
		// Garantindo que o usuário digite apenas um dígito (entre 0 e 9)
		do {
			digito = Integer.parseInt(JOptionPane.showInputDialog("Digite o dígito que deseja buscar (de 0 a 9): "));
		} while (digito < 0 || digito > 9);
		
		// Garantindo que o número tenha de 2 a 6 casas (de 10 até 999999)
		do {
			numero = Integer.parseInt(JOptionPane.showInputDialog("Digite o número principal (entre 10 e 999999): "));
		} while (numero < 10 || numero > 999999);

		// Chamando o método recursivo
		int qtdOcorrencias = ctrl.contarOcorrencias(numero, digito);
		
		JOptionPane.showMessageDialog(null, "O dígito " + digito + " aparece " + qtdOcorrencias + " vez(es) no número " + numero + ".");
	}
}