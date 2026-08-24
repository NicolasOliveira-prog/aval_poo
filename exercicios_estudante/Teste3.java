//teste exercicio 3
public class Teste3{
    //recebe os estudantes e as notas, calculando no fim as medias e aprovados
    public static void main(String[] args){
        Estudante[] estudantes = new Estudante[3];
        estudantes[0] = new Estudante("Mr Beast");
        estudantes[1] = new Estudante("iShowSpeed");
        estudantes[2] = new Estudante("Kai Cenat");

        for(Estudante estudante : estudantes){
            System.out.println("\nNotas de " + estudante.getNome());
            estudante.insereNotas();
        }
            Estudante[] aprovados = Ex3.aprovados(estudantes);
            System.out.println("\n--- APROVADOS ---");

        if(aprovados == null){
            System.out.println("Nenhum estudante foi aprovado.");
        } 
        else{
            for (Estudante estudante : aprovados) {
            System.out.println(estudante.getNome() +" - Média: " + estudante.calculaMedia());
            }
        }
    }
}