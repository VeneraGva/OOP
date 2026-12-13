package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class QuoteTest {

    @Test
    void testSimpleQuote() {
        Quote q = new Quote(new Text.Plain("цитата"));
        assertEquals("> цитата", q.toMarkdown());
    }

    @Test
    void testMultilineQuote() {
        Quote q = new Quote(new Text.Plain("a\nb\nc"));
        assertEquals("> a\n> b\n> c", q.toMarkdown());
    }

    @Test
    void testQuoteWithBold() {
        Quote q = new Quote(new Text.Bold("важно"));
        assertEquals("> **важно**", q.toMarkdown());
    }

    @Test
    void testQuoteWithList() {
        MarkdownList list = new MarkdownList(false,
                new Text.Plain("a"),
                new Text.Plain("b"));
        Quote q = new Quote(list);
        assertEquals("> * a\n> * b", q.toMarkdown());
    }

    @Test
    void testEmptyQuote() {
        Quote q = new Quote(new Text.Plain(""));
        assertEquals("> ", q.toMarkdown());
    }

    @Test
    void testEqualsSameContent() {
        Quote q1 = new Quote(new Text.Plain("a"));
        Quote q2 = new Quote(new Text.Plain("a"));
        assertEquals(q1, q2);
    }

    @Test
    void testEqualsDifferentContent() {
        Quote q1 = new Quote(new Text.Plain("a"));
        Quote q2 = new Quote(new Text.Plain("b"));
        assertNotEquals(q1, q2);
    }

    @Test
    void testEqualsDifferentElementTypes() {
        Quote q1 = new Quote(new Text.Plain("a"));
        Quote q2 = new Quote(new Text.Bold("a"));
        assertNotEquals(q1, q2);
    }

    @Test
    void testEqualsNull() {
        Quote q = new Quote(new Text.Plain("a"));
        assertFalse(q.equals(null));
    }

    @Test
    void testEqualsSameReference() {
        Quote q = new Quote(new Text.Plain("a"));
        assertTrue(q.equals(q));
    }

    @Test
    void testToStringIsMarkdown() {
        Quote q = new Quote(new Text.Plain("hi"));
        assertEquals("> hi", q.toString());
    }
}