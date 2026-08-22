import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Estudante{
    private String nome;
    private List<Double> notas = new ArrayList<>();

    public Estudante(String nome){
        this.nome = nome;
    }
    public void insereNotas(){
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            double nota = scanner.nextDouble();
            notas.add(nota);
        }
    }
    public String getNome(){ 
        return nome; 
    }
    public List<Double> getNotas(){ 
        return notas; 
    }
    public double calculaMedia(){
        if (notas.isEmpty()) return 0;
        double soma = 0;
        for (double nota : notas){
            soma += nota;
        }
        return soma / notas.size();
    }
    public double menorNota(){
        if (notas.isEmpty()) return 0;
        double menor = notas.get(0);
        for (double nota : notas){
            if (nota < menor){
                menor = nota;
            }
        }
        return menor;
    }
}
