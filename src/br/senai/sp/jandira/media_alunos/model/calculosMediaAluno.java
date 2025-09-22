package br.senai.sp.jandira.media_alunos.model;

import java.util.Scanner;

public class calculosMediaAluno {

    String nomeDoAluno;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double mediaSimplesDoAluno;
    String situacao;

    public void receberDados (){


        Scanner leitor = new Scanner(System.in);

        //Está função captura todos os dados do Aluno

        System.out.println("*** CÁLCULO DE MÉDIA ESCOLAR ***");
        System.out.println("-----------------------------------");

        System.out.print("Digite o nome do aluno(a): ");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Digite a primeira nota: ");
        nota1 = leitor.nextDouble();

        System.out.print("Digite a segunda nota: ");
        nota2 = leitor.nextDouble();

        System.out.print("Digite a terceira nota: ");
        nota3 = leitor.nextDouble();

        System.out.print("Digite a quarta nota: ");
        nota4 = leitor.nextDouble();

        calcularMedia();
    }
    public void calcularMedia(){

        //Você pode fazer assim também, porém não é uma convenção de CleanCode:
        // mediaSimplesDoAluno = (nota1 + nota2 + nota3 + nota4) / 4;

        double somaDasNotas = nota1 + nota2+ nota3 + nota4 ;
        mediaSimplesDoAluno = somaDasNotas /4;

        calcularAprovacao();
    }
    public void calcularAprovacao() {

        if (mediaSimplesDoAluno >= 5) {
            //System.out.print("Resultado: O Aluno(a) " + nomeDoAluno + " está aprovado(a)");
            situacao = "A P R O V A D O(A) ";
        } else if (mediaSimplesDoAluno < 3) {
            //System.out.print("Resultado: O Aluno(a) " + nomeDoAluno + " está de reprovado(a)");
            situacao = " R E P R O V A D O(A) ! ";
        } else {
            //System.out.print("Resultado: O Aluno(a) " + nomeDoAluno + " está de recuperação(a)");
            situacao = "de R E C U P E R A Ç Ã O !!";
        }

        mostrarSitucaoDoAluno();

    }
    public void mostrarSitucaoDoAluno(){

        System.out.println("-----------------------------------");
        System.out.println("Média do aluno: " + mediaSimplesDoAluno);
        System.out.println("Resultado: O Aluno(a) " + nomeDoAluno + " está " + situacao );
    }



}
