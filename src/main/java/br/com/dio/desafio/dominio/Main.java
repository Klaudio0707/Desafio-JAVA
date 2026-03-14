package br.com.dio.desafio.dominio;

import java.awt.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args){
    Curso curso = new Curso();
    Curso curso2 = new Curso();
    Mentoria mentoria = new Mentoria();

    curso.setTitulo("Curso Java");
    curso.setDescricao("Descrição curso java");
    curso.setCargaHoraria(9);

    curso2.setTitulo("Curso js");
    curso2.setDescricao("Descrição do curso js");
    curso2.setCargaHoraria(10);
    Conteudo conteudo = new Curso();


    mentoria.setTitulo("Curso de Java");
    mentoria.setDescricao("descriçao mentoria java");
    mentoria.setData(LocalDate.now());



//
//    System.out.println(curso);
//    System.out.println(curso2);
//   System.out.println(mentoria);

    BootCamp bootCamp = new BootCamp();
    bootCamp.setNome("Nome do bootCamp Java");
    bootCamp.setDescricao("Descrição Bootcamp Java Developer ");
    bootCamp.getConteudos().add(curso);
    bootCamp.getConteudos().add(curso2);
    bootCamp.getConteudos().add(mentoria);

    Dev claudio = new Dev();
    claudio.setNome("Cláudio");
    claudio.inscreverBootCamp(bootCamp);
    claudio.progredir();
    claudio.progredir();
    claudio.calcularTotalXp();

        System.out.println("Conteúdos Concluídos Cláudio: " + claudio.getConteudosConcluidos());
        System.out.println("XP Total Cláudio: " + claudio.calcularTotalXp());

    System.out.println("Conteudos inscritos" + claudio.getConteudosInscritos());

    Dev joao = new Dev();
    joao.setNome("Joao");
    joao.inscreverBootCamp(bootCamp);

        System.out.println("Conteudos inscritos" + joao.getConteudosInscritos());

    }
}
