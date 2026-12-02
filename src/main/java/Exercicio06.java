import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio06 {
    public static void main(String[] args) throws Exception {
        Runnable tarefa = () -> {
            for (int i = 0; i < 3; i++) {
                System.out.println(Thread.currentThread().getName());
            }
        };
        Thread primeira = new Thread(tarefa, "Primeira");
        Thread segunda = new Thread(tarefa, "Segunda");
        primeira.start();
        segunda.start();
        primeira.join();
        segunda.join();
    }
}
