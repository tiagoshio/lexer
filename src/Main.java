import edu.fafic.compilers.lexer.Lexer;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class Main {
    public static void main(String[] args) {
        try (InputStream file = new FileInputStream("src/test.code")) {
            Lexer lexer = new Lexer(file);

            while (!lexer.hasEOF()) {
                lexer.readToken();
            }

            lexer.getTokens().forEach(System.out::println);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
