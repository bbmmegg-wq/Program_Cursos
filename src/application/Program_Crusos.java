package application;

import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class Program_Crusos {

	public static void main(String[] args) {
	Locale.setDefault(Locale.US);
	Scanner sc= new Scanner(System.in);
	
	Set<Integer> A = new HashSet<>();
	Set<Integer>B= new HashSet<>();
	Set<Integer>C= new HashSet <>();
	
	
	System.out.printf("How many students for course A ?");
	int qnt= sc.nextInt();
	
	for (int i=0; i<qnt; i++) {
		A.add(sc.nextInt());
	}
	
	System.out.printf("How many students for course B ?");
	int qntB= sc.nextInt();
	
	for (int i=0; i<qntB; i++) {
		B.add(sc.nextInt());
	}
	System.out.printf("How many students for course C ?");
	int qntC= sc.nextInt();
	
	for (int i=0; i<qntC; i++) {
		C.add(sc.nextInt());
	}
	
	
	Set<Integer > D = new HashSet<>(A);
	D.addAll(B);
	D.addAll(C);
	
	System.out.printf("Total Students: "+ D.size());
	sc.close();
	}

}
