package edu.fafic.compilers.lexer;

import edu.fafic.compilers.automata.StateContext;
import edu.fafic.compilers.automata.States;
import edu.fafic.compilers.token.Token;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import static edu.fafic.compilers.token.TokenName.EOF;

public class Lexer {

    private final List<Token> tokens;
    private final BufferedReader reader;
    private final Buffer buffer;
    private final Lookahead lookahead;

    public Lexer(InputStream in) {
        this.tokens = new ArrayList<>();
        this.reader = new BufferedReader(new InputStreamReader(in));
        this.buffer = new Buffer();
        this.lookahead = new Lookahead();
    }

    public void readToken() {
        StateContext ctx = new StateContext(buffer, lookahead, this::accept);

        do {
            int ch = this.readBuffer();
            ctx.accept(ch);
        } while(ctx.getState() != States.FINAL);
    }

    public boolean hasEOF() {
        if (this.tokens.isEmpty()) {
            return false;
        }

        return this.tokens.getLast().name() == EOF;
    }

    public int readBuffer() {
        try {
            return lookahead.isEmpty() ? reader.read() : lookahead.consume();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void accept(Token token) {
        this.tokens.add(token);
    }

    public List<Token> getTokens() {
        return tokens;
    }
}
