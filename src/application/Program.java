package application;

import java.util.Locale;
import java.util.Scanner;

import entities.People;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Quantas pessoas você vai digitar? ");
		int n = sc.nextInt();
		People [] vect = new People[n];
		
		for (int i=0; i<n; i++) {
			System.out.println("Dados da "+ (i+1) + "a pessoa: ");
			System.out.print("Nome: ");
			String name = sc.next();
			System.out.print("Idade: ");
			int age = sc.nextInt();
			vect[i] = new People(name, age);
		}
		int majorAge = 0;
		String majorName = null;
		for (int i =0; i<n; i++) {
		if (majorAge <vect[i].getAge()) {
			majorAge = vect[i].getAge();
			majorName = vect[i].getName();
		}
		}
		System.out.print("Pessoa mais velha: " + majorName);
		
		sc.close();
	}

}
