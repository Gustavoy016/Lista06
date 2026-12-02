import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio05 {
    public static void main(String[] args) throws Exception {
        try (var caminhos = Files.list(Path.of("."))) {
            caminhos.filter(Files::isRegularFile).forEach(System.out::println);
        }
    }
}
