package edu.fafic.compilers.lexer;

public class Buffer {

    public final StringBuffer buffer;

    public Buffer() {
        buffer = new StringBuffer();
    }

    public void append(int codePoint) {
        this.buffer.appendCodePoint(codePoint);
    }

    public String read() {
        return this.buffer.toString();
    }

    public void clear() {
        this.buffer.setLength(0);
    }

    public int last() {
        return this.buffer.codePointBefore(buffer.length());
    }
}
