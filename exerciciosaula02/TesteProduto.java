import java.util.*;
import java.util.stream.Collectors;

public class TesteProduto {
    
    public static void main(String[] args) {
        List<Produto> produtos = Arrays.asList(
            new Produto("Smartphone Samsung", 1200.0, "Eletrônicos"),
            new Produto("Notebook Dell", 2500.0, "Eletrônicos"),
            new Produto("Fone de Ouvido", 300.0, "Eletrônicos"),
            new Produto("TV 55 polegadas", 1800.0, "Eletrônicos"),
            new Produto("Java: Como Programar", 150.0, "Livros"),
            new Produto("Clean Code", 80.0, "Livros"),
            new Produto("Design Patterns", 120.0, "Livros"),
            new Produto("Algoritmos", 200.0, "Livros"),
            new Produto("Mouse Gamer", 250.0, "Eletrônicos"),
            new Produto("Spring Boot na Prática", 90.0, "Livros")
        );
        
        System.out.println("=== EXERCÍCIO A ===");
        exercicioA(produtos);
        
        System.out.println("\n=== EXERCÍCIO B ===");
        exercicioB(produtos);
        
        System.out.println("\n=== EXERCÍCIO C ===");
        exercicioC(produtos);
        
        System.out.println("\n=== EXERCÍCIO D e E ===");
        exercicioDE(produtos);
        
        System.out.println("\n=== EXERCÍCIO F ===");
        exercicioF(produtos);
    }
    
    // a. forEach com if tradicional e stream().filter() para produtos "Eletrônicos"
    public static void exercicioA(List<Produto> produtos) {
        System.out.println("Usando forEach e if tradicional:");
        produtos.forEach(produto -> {
            if ("Eletrônicos".equals(produto.getCategoria())) {
                System.out.println("- " + produto.getNome());
            }
        });
        
        System.out.println("\nUsando stream() e filter():");
        produtos.stream()
                .filter(produto -> "Eletrônicos".equals(produto.getCategoria()))
                .forEach(produto -> System.out.println("- " + produto.getNome()));
    }
    
    // b. Lista de preços > 500 usando filter() e map()
    public static void exercicioB(List<Produto> produtos) {
        List<Double> precosMaioresQue500 = produtos.stream()
                .filter(produto -> produto.getPreco() > 500.0)
                .map(Produto::getPreco)
                .collect(Collectors.toList());
        
        System.out.println("Preços maiores que 500.0:");
        precosMaioresQue500.forEach(preco -> System.out.println("R$ " + preco));
    }
    
    // c. Valor total do estoque de "Livros"
    public static void exercicioC(List<Produto> produtos) {
        double totalLivros = produtos.stream()
                .filter(produto -> "Livros".equals(produto.getCategoria()))
                .mapToDouble(Produto::getPreco)
                .sum();
        
        System.out.printf("Valor total do estoque de Livros: R$ %.2f%n", totalLivros);
    }
    
    // d. Método buscarProdutoPorNome retornando Optional
    public static Optional<Produto> buscarProdutoPorNome(List<Produto> produtos, String nome) {
        return produtos.stream()
                .filter(produto -> produto.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
    
    // e. Testando buscarProdutoPorNome com ifPresent() e orElseThrow()
    public static void exercicioDE(List<Produto> produtos) {
        // Buscando produto que existe
        System.out.println("Buscando 'Smartphone Samsung':");
        buscarProdutoPorNome(produtos, "Smartphone Samsung")
                .ifPresent(produto -> System.out.println("Produto encontrado: " + produto));
        
        // Buscando produto que não existe
        System.out.println("\nBuscando 'iPhone 15':");
        try {
            Produto produtoInexistente = buscarProdutoPorNome(produtos, "iPhone 15")
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));
        } catch (RuntimeException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }
    }
    
    // f. map() com lambda e method reference
    public static void exercicioF(List<Produto> produtos) {
        // Usando expressão lambda
        System.out.println("Nomes dos produtos (usando lambda):");
        List<String> nomesLambda = produtos.stream()
                .map(p -> p.getNome())
                .collect(Collectors.toList());
        nomesLambda.forEach(nome -> System.out.println("- " + nome));
        
        // Usando method reference
        System.out.println("\nNomes dos produtos (usando method reference):");
        List<String> nomesMethodRef = produtos.stream()
                .map(Produto::getNome)
                .collect(Collectors.toList());
        nomesMethodRef.forEach(nome -> System.out.println("- " + nome));
    }
}
