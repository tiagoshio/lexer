package edu.fafic.compilers.token;

public record Token(TokenName name, String lexeme) {
    @Override
    public String toString() {
        return "<%s, %s>".formatted(name, lexeme);
    }
}
