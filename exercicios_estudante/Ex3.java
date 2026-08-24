//deixa mais facil a manipulacao das notas
import java.util.ArrayList;

public class Ex3{
    public static Estudante[] aprovados(Estudante[] estudantes){
        ArrayList<Estudante> listaAprovados = new ArrayList<>();
        for (Estudante estudante : estudantes){
            if (estudante.calculaMedia() >= 6){
                listaAprovados.add(estudante);
            }
        }
        if (listaAprovados.isEmpty()) {
            return null;
        }
        return listaAprovados.toArray(new Estudante[0]);
    }
}