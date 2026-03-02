package br.com.br;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ordemAlfabetica {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<String> nomes = new ArrayList<>();

        System.out.println("Digite nomes (digite 'sair' para finalizar):");

        while(true) {
            String nome = scanner.nextLine();

            if(nome.equalsIgnoreCase("sair")) {
                break;
            }

            nomes.add(nome);
        }

        Collections.sort(nomes);

        System.out.println("Nomes em ordem Alfabética:");
        for (String nome: nomes) {
            System.out.println(nome);
        }

        scanner.close();

    }

}
