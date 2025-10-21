package edu.fafic.compilers.automata;

import edu.fafic.compilers.lexer.Buffer;
import edu.fafic.compilers.lexer.Lookahead;
import edu.fafic.compilers.token.Token;
import edu.fafic.compilers.token.TokenName;

import java.util.function.Consumer;

public class StateContext {
    private State state;
    public Buffer buffer;
    public Lookahead lookahead;
    public Consumer<Token> sink;

    public StateContext(Buffer buffer, Lookahead lookahead, Consumer<Token> sink) {
        this.state = States.INITIAL;
        this.buffer = buffer;
        this.lookahead = lookahead;
        this.sink = sink;
    }

    public State getState() {
        return state;
    }

    public void accept(int ch) {
        this.state = this.state.accept(this, ch);
    }

    public void append(int ch) {
        buffer.append(ch);
    }

    public void unread(int ch) {
        lookahead.store(ch);
    }

    public String currentLexeme() {
        return buffer.read();
    }

    public void emit(TokenName name) {
        Token token = new Token(name, currentLexeme());
        sink.accept(token);
        buffer.clear();
    }

    public int last() {
        return buffer.last();
    }
}
