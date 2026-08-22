public class Teste {
    public static void main(String[] args) {
        Estudante estudante = new Estudante("Nicolas");
        estudante.insereNotas();

        System.out.println("Nome: " + estudante.getNome());
        System.out.println("Notas: " + estudante.getNotas());
        System.out.println("Media: " + estudante.calculaMedia());
        System.out.println("Menor nota: " + estudante.menorNota());
    }
}
