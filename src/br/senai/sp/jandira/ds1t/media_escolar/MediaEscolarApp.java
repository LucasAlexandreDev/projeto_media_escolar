package br.senai.sp.jandira.ds1t.media_escolar;

import br.senai.sp.jandira.ds1t.media_escolar.model.Aluno;

public class MediaEscolarApp {
    public static void main(String[] args) {
        System.out.println("** Calculo de Media Escolar");
        System.out.println("---------------------------");

        Aluno media= new Aluno();
        media.receberDadosDoAluno();
    }
}



