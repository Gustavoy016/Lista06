import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio01 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Path.of("alunos-lista06.txt");
        Files.writeString(arquivo, "Ana e Bruno");
        System.out.println(Files.readString(arquivo));
    }
}
