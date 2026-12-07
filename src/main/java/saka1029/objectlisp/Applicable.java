package saka1029.objectlisp;

public interface Applicable extends Expr {

    Expr apply(Expr args, Env env);

}
