/*
 * Exercicio de Recursividade, número de ocorrências de um número N em uma sequência
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package controller;

public class AnaliseNumeroChaveController {

	public AnaliseNumeroChaveController() {
		super();
	}

	public int contarOcorrencias(int numero, int digito) {
		// Condição de parada: quando o número for fatiado até chegar a zero.
		if (numero == 0) {
			return 0;
		}

		// Isolamos o último dígito do número atual usando o resto da divisão por 10
		int ultimoDigito = numero % 10;

		// Se o último dígito for igual ao que estamos procurando, somamos 1
		if (ultimoDigito == digito) {
			return 1 + contarOcorrencias(numero / 10, digito);
		} 
		// Se não for igual, não somamos nada (0) e continuamos fatiando o número
		else {
			return 0 + contarOcorrencias(numero / 10, digito);
		}
	}
}
