package br.senai.sp.jandira.ds1t.media_escolar.model;

import java.util.Scanner;

public class Aluno {
    String nomeDoAluno;
    double primeiraNota;
    double segundaNota;
    double terceiraNota;
    double quartaNota;
    double mediaFinalDoAluno;
    String situacaoDoAluno;

    public void receberDadosDoAluno(){
        Scanner leitor= new Scanner(System.in);
        System.out.print("Digite o nome do Aluno(a): ");
        nomeDoAluno= leitor.nextLine();

        System.out.print("Digite a primeira nota: ");
        primeiraNota= leitor.nextDouble();

        System.out.print("Digite a segunda nota: ");
        segundaNota= leitor.nextDouble();

        System.out.print("Digite a terceira nota: ");
        terceiraNota= leitor.nextDouble();

        System.out.print("Digite a quarta nota: ");
        quartaNota= leitor.nextDouble();

        calcularMediaDoAluno();
    }

    public void calcularMediaDoAluno(){
        double somaDasNotas= primeiraNota + segundaNota + terceiraNota + quartaNota;
        mediaFinalDoAluno= somaDasNotas / 4.0;

       situacaoDeAprovadoXReprovado();
    }

    public void situacaoDeAprovadoXReprovado(){
        if (mediaFinalDoAluno >= 5.0){
            situacaoDoAluno= "A P R O V A D O(A)";
        }else if (mediaFinalDoAluno < 3.0){
            situacaoDoAluno= "R E P R O V A D O(A) ): ): ";
        }else{
            situacaoDoAluno= "R E C U P E R A Ç Ã O ):";
        }

        exibirResultadoFinalDoAluno();
    }

    public void exibirResultadoFinalDoAluno(){
        System.out.println("---------------------------");
        System.out.println("Média do aluno(a):" +mediaFinalDoAluno);
        System.out.println("Resultado: O(a) aluno(a) " +nomeDoAluno+ " está " +situacaoDoAluno);

    }
}
