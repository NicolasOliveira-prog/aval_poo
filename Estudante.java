//deixa mais facil a manipulacao das notas
import java.util.ArrayList;
//lista de notas
import java.util.List;
//ler a nota com o teclado
import java.util.Scanner;
//deixa botar virgula nas notas
import java.util.Locale;

public class Estudante{
    private String nome;
    private List<Double> notas = new ArrayList<>();

    public Estudante(String nome){
        this.nome = nome;
    }
    //recebe as notas
    public void insereNotas(){
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.of("pt","BR"));
        for (int i=0; i<5; i++){
            System.out.print("Digite a nota " + (i + 1) + ": ");
            double nota = scanner.nextDouble();
            notas.add(nota);
        }
    }
    //gets do nome e notas
    public String getNome(){ 
        return nome; 
    }
    public List<Double> getNotas(){ 
        return notas; 
    }
    //calcula a media
    public double calculaMedia(){
        if (notas.isEmpty()) return 0;
        double soma = 0;
        for (double nota : notas){
            soma = soma + nota;
        }
        return soma / notas.size();
    }
    //sobrecarga no metodo
    public double calculaMedia(int[] pesos){
        double soma = 0;
        int somaPesos = 0;
        for (int i=0; i<5; i++){
            soma = soma + notas.get(i) * pesos[i];
            somaPesos = somaPesos + pesos[i];
        }
        return soma / somaPesos;
    }
    //verifica menor nota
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
