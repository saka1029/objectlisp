package saka1029.objectlisp;

public class DecLispEOFException extends DecLispException {
    public DecLispEOFException(String format, Object... args) {
        super(format, args);
    }
}
