package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadingTest {

    @Test
    void testH1() {
        assertEquals("# Заголовок", new Heading.H1("Заголовок").toMarkdown());
    }

    @Test
    void testH2() {
        assertEquals("## Подзаголовок", new Heading.H2("Подзаголовок").toMarkdown());
    }

    @Test
    void testH3() {
        assertEquals("### Текст", new Heading.H3("Текст").toMarkdown());
    }

    @Test
    void testH4() {
        assertEquals("#### Текст", new Heading.H4("Текст").toMarkdown());
    }

    @Test
    void testH5() {
        assertEquals("##### Текст", new Heading.H5("Текст").toMarkdown());
    }

    @Test
    void testH6() {
        assertEquals("###### Текст", new Heading.H6("Текст").toMarkdown());
    }

    @Test
    void testEmptyContent() {
        assertEquals("# ", new Heading.H1("").toMarkdown());
    }

    @Test
    void testCyrillicContent() {
        assertEquals("## Привет", new Heading.H2("Привет").toMarkdown());
    }

    @Test
    void testEqualsSameLevelSameContent() {
        assertEquals(new Heading.H1("a"), new Heading.H1("a"));
        assertEquals(new Heading.H3("x"), new Heading.H3("x"));
    }

    @Test
    void testEqualsDifferentContent() {
        assertNotEquals(new Heading.H1("a"), new Heading.H1("b"));
    }

    @Test
    void testEqualsDifferentLevels() {
        assertNotEquals(new Heading.H1("a"), new Heading.H2("a"));
        assertNotEquals(new Heading.H2("x"), new Heading.H3("x"));
    }

    @Test
    void testEqualsNull() {
        assertFalse(new Heading.H1("a").equals(null));
    }

    @Test
    void testEqualsSameReference() {
        Heading.H1 h = new Heading.H1("a");
        assertTrue(h.equals(h));
    }

    @Test
    void testToStringIsMarkdown() {
        assertEquals("# hi", new Heading.H1("hi").toString());
    }
}