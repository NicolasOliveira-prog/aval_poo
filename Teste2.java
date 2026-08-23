//teste exercicio 2(usa virgula pra nota decimal, "." ta dando erro)
public class Teste2{
    
    //testar a classe estudante 
    public static void main(String[] args) {
        Estudante estudante = new Estudante("Nicolas");
        estudante.insereNotas();

        System.out.println("Nome: " + estudante.getNome());
        System.out.println("Notas: " + estudante.getNotas());
        System.out.println("Media: " + estudante.calculaMedia());
        System.out.println("Menor nota: " + estudante.menorNota());
    
//teste exercício 4(novo arquivo ficaria feio, e usa virgula pra nota decimal, "." ta dando erro)
    int[] pesos = {1,2,3,1,2};
    System.out.printf("Media ponderada: %.2f", estudante.calculaMedia(pesos));
    }
}

