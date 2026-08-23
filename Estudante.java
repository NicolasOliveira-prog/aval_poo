//fazer o vetor com 5 notas
import java.util.ArrayList;
//deixar mais facil a manipulacao das notas
import java.util.List;
//escrever de forma mais otimizada
import java.util.Scanner;
//botar virgula nas notas
import java.util.Locale;

public class Estudante{
    private String nome;
    private List<Double> notas = new ArrayList<>();

    public Estudante(String nome){
        this.nome = nome;
    }
    public void insereNotas(){
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.of("pt","BR"));
        for (int i = 0; i < 5; i++){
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
            soma = soma + nota;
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
