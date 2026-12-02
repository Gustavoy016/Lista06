import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio03 {
    public static void main(String[] args) throws Exception {
        Files.createDirectories(Path.of("dados", "alunos"));
    }
}
