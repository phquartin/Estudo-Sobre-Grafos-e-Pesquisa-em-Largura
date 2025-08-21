import java.util.List;

public record Pessoa(String nome,
                     boolean isVendedorDeManga,
                     List<Pessoa> vizinhos
) {
}
