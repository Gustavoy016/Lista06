import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio02 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Path.of("alunos-lista06.txt");
        System.out.println(arquivo.toAbsolutePath());
        System.out.println(Files.size(arquivo) + " bytes");
        System.out.println(Files.getLastModifiedTime(arquivo));
    }
}
