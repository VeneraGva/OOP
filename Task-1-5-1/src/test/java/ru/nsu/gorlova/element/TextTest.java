package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TextTest {

    @Test
    void testPlain() {
        Text.Plain p = new Text.Plain("hello");
        assertEquals("hello", p.toMarkdown());
    }

    @Test
    void testBold() {
        Text.Bold b = new Text.Bold("hello");
        assertEquals("**hello**", b.toMarkdown());
    }

    @Test
    void testItalic() {
        Text.Italic i = new Text.Italic("hello");
        assertEquals("*hello*", i.toMarkdown());
    }

    @Test
    void testBoldItalic() {
        Text.BoldItalic bi = new Text.BoldItalic("hello");
        assertEquals("***hello***", bi.toMarkdown());
    }

    @Test
    void testStrikethrough() {
        Text.Strikethrough s = new Text.Strikethrough("hello");
        assertEquals("~~hello~~", s.toMarkdown());
    }

    @Test
    void testCode() {
        Text.Code c = new Text.Code("int x = 1;");
        assertEquals("`int x = 1;`", c.toMarkdown());
    }

    @Test
    void testEqualsSameContent() {
        assertEquals(new Text.Plain("a"), new Text.Plain("a"));
        assertEquals(new Text.Bold("a"), new Text.Bold("a"));
    }

    @Test
    void testEqualsDifferentContent() {
        assertNotEquals(new Text.Plain("a"), new Text.Plain("b"));
        assertNotEquals(new Text.Bold("a"), new Text.Bold("b"));
    }

    @Test
    void testEqualsDifferentClasses() {
        assertFalse(new Text.Plain("a").equals(new Text.Bold("a")));
        assertFalse(new Text.Bold("a").equals(new Text.Italic("a")));
    }

    @Test
    void testToStringIsMarkdown() {
        assertEquals("**hello**", new Text.Bold("hello").toString());
    }

    @Test
    void testEqualsNull() {
        assertFalse(new Text.Plain("a").equals(null));
    }

    @Test
    void testEqualsSameReference() {
        Text.Plain p = new Text.Plain("a");
        assertTrue(p.equals(p));
    }
}