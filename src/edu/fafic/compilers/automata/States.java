package edu.fafic.compilers.automata;

import edu.fafic.compilers.lexemes.AlphabetValidator;
import edu.fafic.compilers.lexemes.LexemeValidator;
import edu.fafic.compilers.token.TokenName;

public enum States implements State {
    INITIAL {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (LexemeValidator.isEOF(ch)) {
                return EOF;
            }
            if (LexemeValidator.isWhitespace(ch)) {
                return INITIAL;
            }

            if (LexemeValidator.isPunctuation(ch)) {
                ctx.append(ch);
                return PUNCTUATION;
            }
            if (LexemeValidator.isAssignment(ch)) {
                ctx.append(ch);
                return ASSIGNMENT;
            }
            if (AlphabetValidator.isLetter(ch) || AlphabetValidator.isUnderline(ch)) {
                ctx.append(ch);
                return KEYWORD_OR_IDENTIFIER;
            }
            if (AlphabetValidator.isDigit(ch)) {
                ctx.append(ch);
                return INTEGER_LITERAL;
            }
            if (AlphabetValidator.isSingleQuote(ch)) {
                ctx.append(ch);
                return CHARACTER_LITERAL;
            }
            if (AlphabetValidator.isDoubleQuote(ch)) {
                ctx.append(ch);
                return STRING_LITERAL;
            }
            if (LexemeValidator.isLogical(ch)) {
                ctx.append(ch);
                return LOGICAL;
            }
            if (LexemeValidator.isRelational(ch)) {
                ctx.append(ch);
                return RELATIONAL;
            }
            if (LexemeValidator.isArithmetic(ch)) {
                ctx.append(ch);
                return ARITHMETIC;
            }
            if (LexemeValidator.isTernary(ch)) {
                ctx.append(ch);
                return TERNARY;
            }

            return INVALID;
        }
    },

    KEYWORD_OR_IDENTIFIER {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (AlphabetValidator.isLetter(ch) || AlphabetValidator.isDigit(ch) || AlphabetValidator.isUnderline(ch)) {
                ctx.append(ch);
                return KEYWORD_OR_IDENTIFIER;
            }

            TokenName type = LexemeValidator.isKeyword(ctx.currentLexeme())
                    ? TokenName.KEYWORD
                    : TokenName.ID;

            if (LexemeValidator.isTerminator(ch) || LexemeValidator.isPunctuation(ch)) {
                ctx.unread(ch);
                ctx.emit(type);
                return FINAL;
            }

            return INVALID;
        }
    },

    INTEGER_LITERAL {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (AlphabetValidator.isDigit(ch)) {
                ctx.append(ch);
                return INTEGER_LITERAL;
            }
            if (AlphabetValidator.isDecimalSeparator(ch)) {
                ctx.append(ch);
                return FLOAT_LITERAL;
            }
            if (LexemeValidator.isTerminator(ch)) {
                ctx.unread(ch);
                ctx.emit(TokenName.INTEGER_LITERAL);
                return FINAL;
            }

            return INVALID;
        }
    },

    FLOAT_LITERAL {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (AlphabetValidator.isDigit(ch)) {
                ctx.append(ch);
                return FLOAT_LITERAL;
            }
            if (LexemeValidator.isTerminator(ch)) {
                ctx.unread(ch);
                ctx.emit(TokenName.FLOAT_LITERAL);
                return FINAL;
            }

            return INVALID;
        }
    },

    STRING_LITERAL {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (LexemeValidator.isEOF(ch)) {
                return INVALID;
            }

            if (AlphabetValidator.isDoubleQuote(ch)) {
                ctx.append(ch);
                ctx.emit(TokenName.STRING_LITERAL);
                return FINAL;
            }

            ctx.append(ch);
            return STRING_LITERAL;
        }
    },

    CHARACTER_LITERAL {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (AlphabetValidator.isLineSeparator(ch) || LexemeValidator.isEOF(ch)) {
                return INVALID;
            }

            int last = ctx.last();

            if (last != '\\' && ch == '\\') {
                ctx.append(ch);
                return CHARACTER_LITERAL;
            }

            ctx.append(ch);
            return CHARACTER_LITERAL_END;
        }
    },

    CHARACTER_LITERAL_END {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (AlphabetValidator.isSingleQuote(ch)) {
                ctx.append(ch);
                ctx.emit(TokenName.CHARACTER_LITERAL);
                return FINAL;
            }

            return INVALID;
        }
    },

    ASSIGNMENT {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (ch == '=') {
                ctx.append(ch);
                return RELATIONAL;
            }

            ctx.unread(ch);
            ctx.emit(TokenName.AS);
            return FINAL;
        }
    },

    LOGICAL {
        @Override
        public State accept(StateContext ctx, int ch) {
            int last = ctx.last();

            if (last == '!') {
                if (ch == '=') {
                    ctx.append(ch);
                    return RELATIONAL;
                }
                ctx.unread(ch);
                ctx.emit(TokenName.LOGICAL);
                return FINAL;
            }

            if (ch == last) {
                ctx.append(ch);
                ctx.emit(TokenName.LOGICAL);
                return FINAL;
            }

            return INVALID;
        }
    },

    RELATIONAL {
        @Override
        public State accept(StateContext ctx, int ch) {
            int last = ctx.last();

            if (last == '<' && ch == '=' || last == '>' && ch == '=') {
                ctx.append(ch);
                ctx.emit(TokenName.RELATIONAL);
                return FINAL;
            }

            ctx.unread(ch);
            ctx.emit(TokenName.RELATIONAL);
            return FINAL;
        }
    },

    ARITHMETIC {
        @Override
        public State accept(StateContext ctx, int ch) {
            int last = ctx.last();

            if (last == '/') {
                if (ch == '/') {
                    ctx.append(ch);
                    return COMMENT;
                }
                if (ch == '*') {
                    ctx.append(ch);
                    return BLOCK_COMMENT;
                }
            }

            ctx.unread(ch);
            ctx.emit(TokenName.ARITHMETIC);
            return FINAL;
        }
    },

    PUNCTUATION {
        @Override
        public State accept(StateContext ctx, int ch) {
            ctx.unread(ch);
            ctx.emit(TokenName.PUNCTUATION);
            return FINAL;
        }
    },

    TERNARY {
        @Override
        public State accept(StateContext ctx, int ch) {
            ctx.unread(ch);
            ctx.emit(TokenName.TERNARY);
            return FINAL;
        }
    },

    COMMENT {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (AlphabetValidator.isLineSeparator(ch) || LexemeValidator.isEOF(ch)) {
                ctx.emit(TokenName.COMMENT);
                return FINAL;
            }

            ctx.append(ch);
            return COMMENT;
        }
    },

    BLOCK_COMMENT {
        @Override
        public State accept(StateContext ctx, int ch) {
            if (LexemeValidator.isEOF(ch)) {
                return INVALID;
            }

            int last = ctx.last();

            if (last == '*' && ch == '/') {
                ctx.append(ch);
                ctx.emit(TokenName.COMMENT);
                return FINAL;
            }

            ctx.append(ch);
            return BLOCK_COMMENT;
        }
    },

    EOF {
        @Override
        public State accept(StateContext ctx, int ch) {
            ctx.emit(TokenName.EOF);
            return FINAL;
        }
    },

    FINAL,

    INVALID {
        @Override
        public State accept(StateContext ctx, int ch) {
            // TODO: Implementar um log de erros mais detalhado com LexicalException
            throw new RuntimeException("O analisador léxico chegou em um estado inválido");
        }
    };

    @Override
    public State accept(StateContext ctx, int ch) {
        return INVALID;
    }
}