public class Teste5{
     public static void main(String[] args) {

        Livro livro = new Livro("One Piece");
        
        System.out.println("=== LIVRO ===");
        System.out.println("Título: " + livro.getTitulo());
        System.out.println("Disponível: " + livro.isDisponivel());

        //pra emprestar o livro
        livro.emprestar();
        System.out.println("Depois do empréstimo: " + livro.isDisponivel());

        //pra devolver o livro
        livro.devolver();
        System.out.println("Depois da devolução: " + livro.isDisponivel());

        System.out.println();

        Periodico periodico = new Periodico("Ao Ashi", 12);

        System.out.println("=== PERIÓDICO ===");
        System.out.println("Título: " + periodico.getTitulo());
        System.out.println("Volume: " + periodico.getNumeroVolume());
    }
}
