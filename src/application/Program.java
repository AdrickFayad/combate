package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Champions;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Champions champions1, champions2;
		
		System.out.println("Digite os dados do primeiro campeão:");
		System.out.print("Nome: ");
		String name = sc.next();
		sc.nextLine();
		System.out.print("Vida inicial: ");
		int life =sc.nextInt();
		System.out.print("Ataque: ");
		int attack = sc.nextInt();
		System.out.print("Armadura: ");
		int armor = sc.nextInt();
		
		champions1 = new Champions(name, life, attack, armor);
		
		System.out.println("\nDigite os dados do segundo  campeão:");
		System.out.print("Nome: ");
		name = sc.next();
		sc.nextLine();
		System.out.print("Vida inicial: ");
		life =sc.nextInt();
		System.out.print("Ataque: ");
		attack = sc.nextInt();
		System.out.print("Armadura: ");
		armor = sc.nextInt();
		
		champions2 = new Champions(name, life, attack, armor);
		
		System.out.print("\nQuantos turnos desseja executar? ");
		int numTurns = sc.nextInt();
		
		for (int turn=1; turn<=numTurns; turn++) {
			if (champions1.getLife() == 0 || champions2.getLife() == 0) {
				break;
			}
			System.out.println("\nResultado do Turno " + turn+":");
			champions2.takeDamage(champions1);
			champions1.takeDamage(champions2);
			System.out.println(champions1.status());
			System.out.println(champions2.status());

		}
		
		System.out.println("\nFIM DO COMBATE");
		sc.close();
	}

}
