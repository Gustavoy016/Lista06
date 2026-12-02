import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio04 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Path.of("alunos-lista06.txt");
        Path backup = Files.createDirectories(Path.of("backup"));
        Files.copy(arquivo, backup.resolve(arquivo.getFileName()), StandardCopyOption.REPLACE_EXISTING);
    }
}
