package edu.fafic.compilers.lexemes;

import static edu.fafic.compilers.lexemes.Lexemes.*;

public class LexemeValidator {

    public static boolean isKeyword(String lexeme) {
        return KEYWORDS.contains(lexeme);
    }

    public static boolean isPunctuation(int ch) {
        return PUNCTUATION.contains((char) ch);
    }

    public static boolean isArithmetic(int ch) {
        return ARITHMETIC.contains((char) ch);
    }

    public static boolean isLogical(int ch) {
        return ch == '&' || ch == '|' || ch == '!';
    }

    public static boolean isRelational(int ch) {
        return ch == '>' || ch == '<';
    }

    public static boolean isTernary(int ch) {
        return ch == TERNARY;
    }

    public static boolean isAssignment(int ch) {
        return ch == ASSIGNMENT;
    }

    public static boolean isEOL(int ch) {
        return ch == EOL;
    }

    public static boolean isEOF(int ch) {
        return ch == EOF;
    }

    public static boolean isWhitespace(int ch) {
        return AlphabetValidator.isWhitespace(ch) || AlphabetValidator.isLineSeparator(ch);
    }

    public static boolean isTerminator(int ch) {
        return isWhitespace(ch) || isEOL(ch) || isEOF(ch);
    }
}
