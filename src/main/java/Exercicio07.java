import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio07 {
    public static void main(String[] args) throws Exception {
        AtomicInteger contador = new AtomicInteger();
        for (int i = 0; i < 100; i++) {
            contador.incrementAndGet();
        }
        System.out.println(contador.get());
    }
}
