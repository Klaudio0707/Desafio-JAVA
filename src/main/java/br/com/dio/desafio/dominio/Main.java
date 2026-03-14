package br.com.dio.desafio.dominio;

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

    mentoria.setTitulo("Curso de Java");
    mentoria.setDescricao("descriçao mentoria java");
    mentoria.setData(LocalDate.now());


    System.out.println(curso);
    System.out.println(curso2);
   System.out.println(mentoria);
    }
}
