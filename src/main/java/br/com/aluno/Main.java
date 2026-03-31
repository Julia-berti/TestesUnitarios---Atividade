package br.com.aluno;

import br.com.aluno.model.Aluno;
import br.com.aluno.service.AlunoService;

import java.util.Scanner;

public class Main
{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a primeira nota:");
        double n1 = scanner.nextDouble();

        System.out.println("Digite a segunda nota:");
        double n2 = scanner.nextDouble();

        System.out.println("Digite a terceira nota:");
        double n3 = scanner.nextDouble();

        if (n1 < 0 || n1 > 10 || n2 < 0 || n2 > 10 || n3 < 0 || n3 > 10) {
            System.out.println("Notas inválidas! Use valores entre 0 e 10.");
            return;
        }

        Aluno aluno = new Aluno(n1, n2, n3);
        AlunoService service = new AlunoService();

        double media = service.calcularMedia(aluno);
        String status = service.verificarStatus(media);

        System.out.printf("Média: %.2f\n", media);
        System.out.println("Status: " + status);
    }
}
