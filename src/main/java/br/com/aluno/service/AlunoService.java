package br.com.aluno.service;

import br.com.aluno.model.Aluno;

public class AlunoService {
    public double calcularMedia(Aluno aluno) {
        return (aluno.getNota1() + aluno.getNota2() + aluno.getNota3()) / 3;
    }

    public String verificarStatus(double media) {
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 4) {
            return "2ª Oportunidade";
        } else {
            return "Reprovado";
        }
    }
}
