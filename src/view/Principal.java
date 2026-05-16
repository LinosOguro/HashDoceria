package view;

import java.util.Scanner;

import br.elinos.HashTable.HashTable;
import model.Chocolate;

public class Principal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashTable<Chocolate> chocolate = new HashTable<>(5);
		
		int opc = 0;
		
		while (opc != 9) {
			System.out.println("\n=== CHOCOLATERIA ==="
					+ "\n1 - Cadastrar chocolate"
					+ "\n2 - Buscar chocolate"
					+ "\n3 - Remover chocolate"
					+ "\n4 - Listar categoria"
					+ "\n9 - Sair");
			opc = sc.nextInt();
			
			try {
				switch(opc) {
				case 1:
					Chocolate c = new Chocolate();

					System.out.print("Comprimento: ");
					c.comprimento = sc.nextDouble();

					System.out.print("Largura: ");
					c.largura = sc.nextDouble();

					System.out.print("Altura: ");
					c.altura = sc.nextDouble();

					c.calcularVolume();

					if (c.volume >= 50 && c.volume <= 60) {
						c.tipo = "Bombom";
						c.peso = 60;
					} else if (c.volume >= 100 && c.volume <= 110) {
						c.tipo = "Pavê";
						c.peso = 115;
					} else if (c.volume >= 150 && c.volume <= 165) {
						c.tipo = "Brigadeiro";
						c.peso = 160;
					} else if (c.volume >= 200 && c.volume <= 220) {
						c.tipo = "Bolo";
						c.peso = 215;
					} else if (c.volume >= 260 && c.volume <= 280) {
						c.tipo = "Ovo de Páscoa";
						c.peso = 280;
					} else {
						c.tipo = "Desconhecido";
						c.peso = 0;
					}
					chocolate.add(c);
					System.out.println("\nChocolate cadastrado!");
					System.out.println(c);
					break;

				case 2:
					Chocolate busca = new Chocolate();
					System.out.print("Volume do chocolate: ");
					busca.volume = sc.nextDouble();
					busca = chocolate.get(busca);
					System.out.println(busca);
					break;

				case 3:
					Chocolate remover = new Chocolate();
					System.out.print("Volume do chocolate: ");
					remover.volume = sc.nextDouble();
					chocolate.remove(remover);
					System.out.println("\nChocolate removido!");
					break;

				case 4:
					System.out.println("\n0 - Bombom"
							+ "\n1 - Pavê"
							+ "\n2 - Brigadeiro"
							+ "\n3 - Bolo"
							+ "\n4 - Ovo de Páscoa");

					int categoria = sc.nextInt();
					System.out.println();
					chocolate.listarPosicoes(categoria);
					break;

				case 9:
					System.out.println("\nEncerrando...");
					break;

				default:
					System.out.println("\nOpção inválida!");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		sc.close();
	}
}
