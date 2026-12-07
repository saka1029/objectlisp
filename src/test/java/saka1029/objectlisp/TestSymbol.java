package saka1029.objectlisp;

import static org.junit.Assert.*;
import static saka1029.objectlisp.Common.*;

import org.junit.Test;

public class TestSymbol {

    @Test 
    public void testSym() {
        assertEquals("name", sym(sym("name")));
    }
}
