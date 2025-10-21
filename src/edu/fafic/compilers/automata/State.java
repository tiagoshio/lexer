package edu.fafic.compilers.automata;

public interface State {
    State accept(StateContext ctx, int ch);
}
