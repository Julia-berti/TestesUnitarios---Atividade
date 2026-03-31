package br.com.aluno.service;

import br.com.aluno.model.Aluno;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AlunoServiceTest {
    @Test
    public void deveCalcularMediaEAprovarAluno() {
        Aluno aluno = new Aluno(7, 8, 6);
        AlunoService service = new AlunoService();

        double media = service.calcularMedia(aluno);
        String status = service.verificarStatus(media);

        assertEquals(7.0, media, 0.01);
        assertEquals("Aprovado", status);
    }

    @Test
    public void deveRetornarSegundaOportunidade() {
        Aluno aluno = new Aluno(5, 4, 6);
        AlunoService service = new AlunoService();

        double media = service.calcularMedia(aluno);
        String status = service.verificarStatus(media);

        assertEquals("2ª Oportunidade", status);
    }

    @Test
    public void deveReprovarAluno() {
        Aluno aluno = new Aluno(2, 3, 4);
        AlunoService service = new AlunoService();

        double media = service.calcularMedia(aluno);
        String status = service.verificarStatus(media);

        assertEquals("Reprovado", status);
    }
}
