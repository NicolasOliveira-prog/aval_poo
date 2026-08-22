import java.util.ArrayList;

    public class Estudante{
    private ArrayList<Double> notas;
    private String nome;
    private ArrayList<Integer> quantidade;

    public Estudante (String nome){
        this.nome = nome;
        this.notas = new ArrayList<>();
        this.quantidade = new ArrayList<>();
    }
        public String getNome(){
        return nome;
    }
        public void setNome(String nome){
        this.nome = nome;
    }
        public ArrayList<Double> getNotas(){
        return notas;
    }
        public ArrayList<Integer> getPesos(){
        return quantidade;
    }
