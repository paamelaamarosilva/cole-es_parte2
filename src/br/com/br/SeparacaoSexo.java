package br.com.br;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SeparacaoSexo {

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            List<String> masculino = new ArrayList<>();
            List<String> feminino = new ArrayList<>();

            System.out.println("Digite vários nomes e sexo separados por vírgula.");
            System.out.println("Exemplo: Ana-F,Joao-M,Maria-F");

            String entrada = scanner.nextLine();

            // 1️⃣ Primeiro split → separa cada pessoa
            String[] pessoas = entrada.split(",");

            // 2️⃣ Percorre o array
            for (String pessoa : pessoas) {

                // 3️⃣ Segundo split → separa nome e sexo
                String[] dados = pessoa.split("-");

                String nome = dados[0];
                String sexo = dados[1];

                if (sexo.equalsIgnoreCase("M")) {
                    masculino.add(nome);
                } else if (sexo.equalsIgnoreCase("F")) {
                    feminino.add(nome);
                }
            }

            System.out.println("Grupo Masculino: " + masculino);
            System.out.println("Grupo Feminino: " + feminino);

            scanner.close();
        }
    }

