import java.nio.file.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class Exercicio08 {
    public static void main(String[] args) throws Exception {
        System.out.println(soma(3, 4));
    }

    static int soma(int a, int b) {
        return a + b;
    }
}
