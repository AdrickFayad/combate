package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Champions;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Champions champions;
		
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
		

		
		sc.close();
	}

}
