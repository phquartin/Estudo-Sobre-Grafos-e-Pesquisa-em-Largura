import java.util.*;

public class Main {
    public static void main(String[] args) {

        // SEGUNDO GRAU
        Pessoa pessoaSegundoGrau1 = new Pessoa("Segundo Grau 1", false, List.of());
        Pessoa pessoaSegundoGrau2 = new Pessoa("Segundo Grau 2", true, List.of());

        // PRIMEIRO GRAU
        Pessoa pessoaPrimeiroGrau1 = new Pessoa("Primeiro Grau 1", false, List.of());
        Pessoa pessoaPrimeiroGrau2 = new Pessoa("Primeiro Grau 2", false, List.of(pessoaSegundoGrau1));
        Pessoa pessoaPrimeiroGrau3 = new Pessoa("Primeiro Grau 3", false, List.of());
        Pessoa pessoaPrimeiroGrau4 = new Pessoa("Primeiro Grau 4", false, List.of());
        Pessoa pessoaPrimeiroGrau5 = new Pessoa("Primeiro Grau 5", false, List.of());
        Pessoa pessoaPrimeiroGrau6 = new Pessoa("Primeiro Grau 6", false, List.of(pessoaSegundoGrau1, pessoaSegundoGrau2));

        List<Pessoa> pessoasPrimeiroGrau = List.of(
                pessoaPrimeiroGrau1,
                pessoaPrimeiroGrau2,
                pessoaPrimeiroGrau3,
                pessoaPrimeiroGrau4,
                pessoaPrimeiroGrau5,
                pessoaPrimeiroGrau6
        );

        // INICIO
        Pessoa eu = new Pessoa("eu", false, pessoasPrimeiroGrau);


        acharVendedorDeManga(eu);

    }

    private static void acharVendedorDeManga(Pessoa pessoaPrincipal) {
        int i = 0;
        Queue<Pessoa> filaVertices = new LinkedList<>();
        filaVertices.add(pessoaPrincipal);
        Set<Pessoa> pessoasJaVerificadas = new HashSet<>();

        while (!filaVertices.isEmpty()) {
            Pessoa pessoaAtual = filaVertices.remove();
            if(!pessoasJaVerificadas.contains(pessoaAtual)) {
                i++;

                if (pessoaAtual.isVendedorDeManga()) {
                    System.out.println("Vendedor de Manga foi encontrado. \nNome: " + pessoaAtual.nome() + " \nTentativas: " + i);
                    return;
                }

                System.out.println(pessoaAtual.nome() + " nao eh o vendedor");
                pessoasJaVerificadas.add(pessoaAtual);
                filaVertices.addAll(pessoaAtual.vizinhos());
            }
        }
    }

}