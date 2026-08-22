    import java.util.ArrayList;

    public class Estudante{
    private ArrayList<Double> notas;
    private String nome;

    public Estudante (String nome){
    this.nome = nome;
    this.notas = new ArrayList<>();
    }
    public String getNome(){
    return nome;
    }
    public ArrayList<Double> getNotas(){
    return notas;
    }
    public int insereNotas(Double nota){
    for (int i = 0; i < 5; i++){
        notas.add(nota);
        }
    }
    public double calculaMedia(){
        double soma = 0.0;
        double media;
        for (int i = 0; i < notas.size(); i++){
            soma = soma + notas.get(i);
        }
        media = soma/notas.size();   
        return media;
    }
    public double menorNota(){
        double menor = notas.get(0);
        for (int i = 0; i < notas.size(); i++){
            if (menor > notas.get(i)){
                menor = notas.get(i);
            }
        }
        return menor;
    }
}
