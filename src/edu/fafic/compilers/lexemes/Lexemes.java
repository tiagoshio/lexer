package edu.fafic.compilers.lexemes;

import java.util.Set;

public class Lexemes {

    public static final Set<String> KEYWORDS = Set.of(
            "char", "int", "true", "false", "void", "if", "else", "do", "while",
            "import", "package", "class", "public", "private", "static", "final", "boolean", "float"
    ); // TODO: "true" e "false" são Boolean Literals

    public static final Set<Character> PUNCTUATION = Set.of(
            '(', ')', '[', ']', '{', '}', '<', '>', ':', ';', ',', '.'
    );

    public static final Set<Character> ARITHMETIC = Set.of(
            '+', '-', '*', '/'
    );

    public static final Character TERNARY = '?';

    public static final Character ASSIGNMENT = '=';

    public static final Character EOL = ';';

    public static final int EOF = -1;
}
