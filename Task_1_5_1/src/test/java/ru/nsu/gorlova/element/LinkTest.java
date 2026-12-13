package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LinkTest {

    @Test
    void testSimpleLink() {
        Link l = new Link("Google", "https://google.com");
        assertEquals("[Google](https://google.com)", l.toMarkdown());
    }

    @Test
    void testEmptyName() {
        Link l = new Link("", "https://example.com");
        assertEquals("[](https://example.com)", l.toMarkdown());
    }

    @Test
    void testEmptyUrl() {
        Link l = new Link("text", "");
        assertEquals("[text]()", l.toMarkdown());
    }

    @Test
    void testCyrillicName() {
        Link l = new Link("Яндекс", "https://ya.ru");
        assertEquals("[Яндекс](https://ya.ru)", l.toMarkdown());
    }

    @Test
    void testEqualsSameFields() {
        Link l1 = new Link("a", "u");
        Link l2 = new Link("a", "u");
        assertEquals(l1, l2);
    }

    @Test
    void testEqualsDifferentName() {
        Link l1 = new Link("a", "u");
        Link l2 = new Link("b", "u");
        assertNotEquals(l1, l2);
    }

    @Test
    void testEqualsDifferentUrl() {
        Link l1 = new Link("a", "u1");
        Link l2 = new Link("a", "u2");
        assertNotEquals(l1, l2);
    }

    @Test
    void testEqualsNull() {
        Link l = new Link("a", "u");
        assertFalse(l.equals(null));
    }

    @Test
    void testEqualsSameReference() {
        Link l = new Link("a", "u");
        assertTrue(l.equals(l));
    }

    @Test
    void testEqualsDifferentClass() {
        Link l = new Link("a", "u");
        Image img = new Image("a", "u");
        assertNotEquals(l, img);
    }

    @Test
    void testToStringIsMarkdown() {
        Link l = new Link("x", "y");
        assertEquals("[x](y)", l.toString());
    }
}