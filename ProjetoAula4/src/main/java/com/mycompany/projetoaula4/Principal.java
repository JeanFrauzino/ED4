/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoaula4;

import java.util.Scanner;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Classe principal para execução da coletânea de algoritmos.
 */
public class Principal { // <-- Repare que o nome da classe agora é "Principal"

    // Scanner global para ser usado por todos os métodos
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n\n--- MENU GERAL DE ALGORITMOS ---");
            System.out.println("346 - Manipulação de Frase");
            System.out.println("348 - Média de 5 Alunos");
            System.out.println("351 - Buscar Nome por Posição");
            System.out.println("354 - Verificar Par ou Ímpar");
            System.out.println("356 - Situação de 15 Alunos");
            System.out.println("358 - Análise de Lucro de Mercadorias");
            System.out.println("360 - Horóscopo por Data de Nascimento");
            System.out.println("362 - Elementos Comuns em Conjuntos");
            System.out.println("370 - Reserva de Passagens Aéreas");
            System.out.println("394 - Média Ponderada de 50 Alunos");
            System.out.println("413 - Matriz e Raiz de Ímpares");
            System.out.println("419 - Diferença entre Matrizes");
            System.out.println("0 - Sair do Programa");
            System.out.print("\nEscolha o algoritmo que deseja executar: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do scanner

            switch (opcao) {
                case 346:
                    algoritmo346();
                    break;
                case 348:
                    algoritmo348();
                    break;
                case 351:
                    algoritmo351();
                    break;
                case 354:
                    algoritmo354();
                    break;
                case 356:
                    algoritmo356();
                    break;
                case 358:
                    algoritmo358();
                    break;
                case 360:
                    algoritmo360();
                    break;
                case 362:
                    algoritmo362();
                    break;
                case 370:
                    algoritmo370();
                    break;
                case 394:
                    algoritmo394();
                    break;
                case 413:
                    algoritmo413();
                    break;
                case 419:
                    algoritmo419();
                    break;
                case 0:
                    System.out.println("Encerrando o programa. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
        
        scanner.close();
    }

    /**
     * Algoritmo 346: Menu de manipulação de frases.
     */
    public static void algoritmo346() {
        System.out.print("\nALGORITMO 346 - Digite uma frase: ");
        String frase = scanner.nextLine();
        int opcao;

        do {
            System.out.println("\nMENU");
            System.out.println("1 - Imprime o comprimento da frase");
            System.out.println("2 - Imprime os dois primeiros e os dois últimos caracteres da frase");
            System.out.println("3 - Imprime a frase espelhada");
            System.out.println("4 - Termina o algoritmo");
            System.out.print("OPCAO: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.println("Comprimento da frase: " + frase.length());
                    break;
                case 2:
                    if (frase.length() < 4) {
                        System.out.println("A frase é muito curta para esta operação.");
                    } else {
                        System.out.println("Dois primeiros: " + frase.substring(0, 2));
                        System.out.println("Dois últimos: " + frase.substring(frase.length() - 2));
                    }
                    break;
                case 3:
                    String espelhada = new StringBuilder(frase).reverse().toString();
                    System.out.println("Frase espelhada: " + espelhada);
                    break;
                case 4:
                    System.out.println("Retornando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 4);
    }

    /**
     * Algoritmo 348: Armazena nome e duas notas de 5 alunos e imprime listagem com a média.
     */
    public static void algoritmo348() {
        System.out.println("\nALGORITMO 348 - Cadastro de Notas");
        String[] nomes = new String[5];
        double[] nota1 = new double[5];
        double[] nota2 = new double[5];
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do " + (i + 1) + "º aluno: ");
            nomes[i] = scanner.nextLine();
            System.out.print("Digite a 1ª nota de " + nomes[i] + ": ");
            nota1[i] = scanner.nextDouble();
            System.out.print("Digite a 2ª nota de " + nomes[i] + ": ");
            nota2[i] = scanner.nextDouble();
            scanner.nextLine(); // Limpa o buffer
        }

        System.out.println("\n--- Listagem de Alunos ---");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "NOME", "NOTA 1", "NOTA 2", "MÉDIA");
        for (int i = 0; i < 5; i++) {
            double media = (nota1[i] + nota2[i]) / 2.0;
            System.out.printf("%-20s %-10.1f %-10.1f %-10.1f\n", nomes[i], nota1[i], nota2[i], media);
        }
    }

    /**
     * Algoritmo 351: Armazena 5 nomes e busca por um número correspondente.
     */
    public static void algoritmo351() {
        System.out.println("\nALGORITMO 351 - Busca de Nomes");
        String[] nomes = new String[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º nome: ");
            nomes[i] = scanner.nextLine();
        }

        System.out.print("\nDigite um número de 1 a 5 para buscar um nome: ");
        int posicao = scanner.nextInt();
        
        if (posicao >= 1 && posicao <= 5) {
            System.out.println("O nome na posição " + posicao + " é: " + nomes[posicao - 1]);
        } else {
            System.out.println("Número inválido. Deve ser entre 1 e 5.");
        }
    }

    /**
     * Algoritmo 354: Armazena 15 números e classifica como par ou ímpar.
     */
    public static void algoritmo354() {
        System.out.println("\nALGORITMO 354 - Par ou Ímpar");
        int[] num = new int[15];
        for (int i = 0; i < 15; i++) {
            System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
            num[i] = scanner.nextInt();
        }

        System.out.println("\n--- Classificação ---");
        for (int i = 0; i < 15; i++) {
            String tipo = (num[i] % 2 == 0) ? "Par" : "Ímpar";
            System.out.println((i + 1) + ". Número " + num[i] + " é " + tipo);
        }
    }

    /**
     * Algoritmo 356: Armazena dados de 15 alunos, calcula média e situação (AP/RP).
     */
    public static void algoritmo356() {
        System.out.println("\nALGORITMO 356 - Situação dos Alunos");
        final int NUM_ALUNOS = 15;
        String[] nomes = new String[NUM_ALUNOS];
        double[] pr1 = new double[NUM_ALUNOS];
        double[] pr2 = new double[NUM_ALUNOS];
        long[] medias = new long[NUM_ALUNOS];
        String[] situacoes = new String[NUM_ALUNOS];

        for (int i = 0; i < NUM_ALUNOS; i++) {
            System.out.print("Nome do " + (i + 1) + "º aluno: ");
            nomes[i] = scanner.nextLine();
            System.out.print("Nota PR1 de " + nomes[i] + ": ");
            pr1[i] = scanner.nextDouble();
            System.out.print("Nota PR2 de " + nomes[i] + ": ");
            pr2[i] = scanner.nextDouble();
            scanner.nextLine(); // Limpa o buffer

            double mediaCalc = (pr1[i] + pr2[i]) / 2.0;
            medias[i] = Math.round(mediaCalc);
            situacoes[i] = (medias[i] >= 6) ? "AP" : "RP";
        }

        System.out.println("\n--- Boletim da Turma ---");
        System.out.printf("%-20s %-10s %-10s %-10s %-10s\n", "NOME", "PR1", "PR2", "MÉDIA", "SITUAÇÃO");
        for (int i = 0; i < NUM_ALUNOS; i++) {
            System.out.printf("%-20s %-10.1f %-10.1f %-10d %-10s\n", nomes[i], pr1[i], pr2[i], medias[i], situacoes[i]);
        }
    }

    /**
     * Algoritmo 358: Analisa o lucro de 100 mercadorias.
     */
    public static void algoritmo358() {
        System.out.println("\nALGORITMO 358 - Análise de Lucro");
        int lucroMenor10 = 0;
        int lucroEntre10e20 = 0;
        int lucroMaior20 = 0;

        for (int i = 0; i < 100; i++) {
            System.out.print("Preço de compra da mercadoria " + (i + 1) + ": ");
            double precoCompra = scanner.nextDouble();
            System.out.print("Preço de venda da mercadoria " + (i + 1) + ": ");
            double precoVenda = scanner.nextDouble();

            double lucroPercentual = ((precoVenda - precoCompra) / precoCompra) * 100.0;

            if (lucroPercentual < 10.0) {
                lucroMenor10++;
            } else if (lucroPercentual <= 20.0) {
                lucroEntre10e20++;
            } else {
                lucroMaior20++;
            }
        }
        
        System.out.println("\n--- Relatório de Lucro ---");
        System.out.println("Mercadorias com lucro < 10%: " + lucroMenor10);
        System.out.println("Mercadorias com 10% <= lucro <= 20%: " + lucroEntre10e20);
        System.out.println("Mercadorias com lucro > 20%: " + lucroMaior20);
    }
    
    /**
     * Algoritmo 360: Imprime o horóscopo a partir da data de nascimento (ddmm).
     */
    public static void algoritmo360() {
        System.out.println("\nALGORITMO 360 - Horóscopo");
        int data;
        do {
            System.out.print("Digite a data no formato DDMM (ou 9999 para sair): ");
            data = scanner.nextInt();
            if (data == 9999) break;

            int dia = data / 100;
            int mes = data % 100;
            String signo = "";

            switch (mes) {
                case 1: signo = (dia <= 20) ? "Capricórnio" : "Aquário"; break;
                case 2: signo = (dia <= 19) ? "Aquário" : "Peixes"; break;
                case 3: signo = (dia <= 20) ? "Peixes" : "Áries"; break;
                case 4: signo = (dia <= 20) ? "Áries" : "Touro"; break;
                case 5: signo = (dia <= 20) ? "Touro" : "Gêmeos"; break;
                case 6: signo = (dia <= 20) ? "Gêmeos" : "Câncer"; break;
                case 7: signo = (dia <= 21) ? "Câncer" : "Leão"; break;
                case 8: signo = (dia <= 22) ? "Leão" : "Virgem"; break;
                case 9: signo = (dia <= 22) ? "Virgem" : "Libra"; break;
                case 10: signo = (dia <= 22) ? "Libra" : "Escorpião"; break;
                case 11: signo = (dia <= 21) ? "Escorpião" : "Sagitário"; break;
                case 12: signo = (dia <= 21) ? "Sagitário" : "Capricórnio"; break;
                default: signo = "Data inválida";
            }
            System.out.println("Seu signo é: " + signo);

        } while (data != 9999);
    }

    /**
     * Algoritmo 362: Encontra elementos comuns entre dois conjuntos de números.
     */
    public static void algoritmo362() {
        System.out.println("\nALGORITMO 362 - Elementos Comuns");
        int[] conjunto1 = new int[10];
        int[] conjunto2 = new int[20];
        
        System.out.println("Digite os 10 elementos do primeiro conjunto:");
        for(int i = 0; i < 10; i++) {
            System.out.print((i+1) + "º: ");
            conjunto1[i] = scanner.nextInt();
        }

        System.out.println("\nDigite os 20 elementos do segundo conjunto:");
        for(int i = 0; i < 20; i++) {
            System.out.print((i+1) + "º: ");
            conjunto2[i] = scanner.nextInt();
        }

        Set<Integer> set1 = new HashSet<>();
        for (int num : conjunto1) {
            set1.add(num);
        }

        Set<Integer> comuns = new HashSet<>();
        for (int num : conjunto2) {
            if (set1.contains(num)) {
                comuns.add(num);
            }
        }
        
        System.out.println("\nElementos comuns (sem repetição): " + comuns);
    }

    /**
     * Algoritmo 370: Gerencia reservas de passagens aéreas.
     */
    public static void algoritmo370() {
        System.out.println("\nALGORITMO 370 - Reservas Aéreas");
        final int MAX_VOOS = 10;
        int[] numerosVoos = new int[MAX_VOOS];
        int[] lugaresDisponiveis = new int[MAX_VOOS];
        int numVoosCadastrados = 0;

        System.out.print("Quantos voos deseja cadastrar (máx 10)? ");
        numVoosCadastrados = scanner.nextInt();

        for (int i = 0; i < numVoosCadastrados; i++) {
            System.out.print("Número do " + (i + 1) + "º voo: ");
            numerosVoos[i] = scanner.nextInt();
            System.out.print("Quantidade de lugares disponíveis: ");
            lugaresDisponiveis[i] = scanner.nextInt();
        }
        
        int identidade, vooDesejado;
        do {
            System.out.print("\nDigite sua identidade (ou 0 para sair): ");
            identidade = scanner.nextInt();
            if (identidade == 0) break;

            System.out.print("Digite o número do voo desejado: ");
            vooDesejado = scanner.nextInt();
            
            int indiceVoo = -1;
            for(int i = 0; i < numVoosCadastrados; i++) {
                if(numerosVoos[i] == vooDesejado) {
                    indiceVoo = i;
                    break;
                }
            }

            if (indiceVoo != -1) {
                if(lugaresDisponiveis[indiceVoo] > 0) {
                    lugaresDisponiveis[indiceVoo]--;
                    System.out.println("Reserva confirmada para identidade " + identidade + " no voo " + vooDesejado);
                } else {
                    System.out.println("Voo lotado. Não há lugares disponíveis.");
                }
            } else {
                System.out.println("Voo inexistente.");
            }

        } while (true);
    }
    
    /**
     * Algoritmo 394: Menu para gerenciar dados de 50 alunos com média ponderada.
     */
    public static void algoritmo394() {
        System.out.println("\nALGORITMO 394 - Escola Viva");
        final int NUM_ALUNOS = 50; // Para teste, pode reduzir este número
        String[] nomes = new String[NUM_ALUNOS];
        double[] nota1 = new double[NUM_ALUNOS];
        double[] nota2 = new double[NUM_ALUNOS];
        double[] medias = new double[NUM_ALUNOS];
        int opcao;

        do {
            System.out.println("\nESCOLA VIVA");
            System.out.println("1 - Entrar nomes");
            System.out.println("2 - Entrar 1ª nota");
            System.out.println("3 - Entrar 2ª nota");
            System.out.println("4 - Calcular média");
            System.out.println("5 - Listar no display");
            System.out.println("6 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    for (int i=0; i < NUM_ALUNOS; i++) {
                        System.out.print("Nome do aluno " + (i+1) + ": ");
                        nomes[i] = scanner.nextLine();
                    }
                    break;
                case 2:
                    for (int i=0; i < NUM_ALUNOS; i++) {
                        System.out.print("1ª nota de " + nomes[i] + ": ");
                        nota1[i] = scanner.nextDouble();
                    }
                    break;
                case 3:
                    for (int i=0; i < NUM_ALUNOS; i++) {
                        System.out.print("2ª nota de " + nomes[i] + ": ");
                        nota2[i] = scanner.nextDouble();
                    }
                    break;
                case 4:
                    for (int i=0; i < NUM_ALUNOS; i++) {
                        medias[i] = (nota1[i] * 3 + nota2[i] * 7) / 10.0;
                    }
                    System.out.println("Médias calculadas com sucesso!");
                    break;
                case 5:
                    System.out.println("\n--- Listagem de Alunos ---");
                    System.out.printf("%-20s %-10s %-10s %-10s\n", "NOME", "NOTA 1", "NOTA 2", "MÉDIA");
                    for (int i = 0; i < NUM_ALUNOS; i++) {
                        System.out.printf("%-20s %-10.1f %-10.1f %-10.1f\n", nomes[i], nota1[i], nota2[i], medias[i]);
                    }
                    break;
                case 6:
                    System.out.println("Retornando ao menu principal...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 6);
    }

    /**
     * Algoritmo 413: Cria matriz 5x5, imprime e calcula raiz da soma dos quadrados dos ímpares abaixo da DS.
     */
    public static void algoritmo413() {
        System.out.println("\nALGORITMO 413 - Matriz e Raiz");
        int[][] matriz = new int[5][5];

        System.out.println("Digite os valores da matriz 5x5:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Matriz[" + i + "][" + j + "]: ");
                matriz[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nMatriz completa:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        double somaQuadradosImpares = 0;
        // DS (Diagonal Secundária): i + j == n - 1 (aqui, i + j == 4)
        // Abaixo da DS: i + j > n - 1 (aqui, i + j > 4)
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if ((i + j > 4) && (matriz[i][j] % 2 != 0)) {
                    somaQuadradosImpares += Math.pow(matriz[i][j], 2);
                }
            }
        }

        double raiz = Math.sqrt(somaQuadradosImpares);
        System.out.printf("\nA raiz quadrada da soma dos quadrados dos ímpares abaixo da diagonal secundária é: %.2f\n", raiz);
    }

    /**
     * Algoritmo 419: Gera e imprime a matriz diferença entre duas matrizes 5x5.
     */
    public static void algoritmo419() {
        System.out.println("\nALGORITMO 419 - Matriz Diferença");
        int[][] matrizA = new int[5][5];
        int[][] matrizB = new int[5][5];
        int[][] matrizDiferenca = new int[5][5];

        System.out.println("Digite os valores da Matriz A (5x5):");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("A[" + i + "][" + j + "]: ");
                matrizA[i][j] = scanner.nextInt();
            }
        }

        System.out.println("\nDigite os valores da Matriz B (5x5):");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("B[" + i + "][" + j + "]: ");
                matrizB[i][j] = scanner.nextInt();
            }
        }
        
        // Calcula a diferença
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                matrizDiferenca[i][j] = matrizA[i][j] - matrizB[i][j];
            }
        }
        
        System.out.println("\nMatriz Diferença (A - B):");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matrizDiferenca[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
