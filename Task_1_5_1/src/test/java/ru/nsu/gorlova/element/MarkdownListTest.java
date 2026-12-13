package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MarkdownListTest {

    @Test
    void testBulletList() {
        MarkdownList list = new MarkdownList(false,
                new Text.Plain("a"),
                new Text.Plain("b"),
                new Text.Plain("c"));
        assertEquals("* a\n* b\n* c", list.toMarkdown());
    }

    @Test
    void testOrderedList() {
        MarkdownList list = new MarkdownList(true,
                new Text.Plain("a"),
                new Text.Plain("b"),
                new Text.Plain("c"));
        assertEquals("1. a\n2. b\n3. c", list.toMarkdown());
    }

    @Test
    void testEmptyList() {
        MarkdownList list = new MarkdownList(false);
        assertEquals("", list.toMarkdown());
    }

    @Test
    void testNestedBulletList() {
        MarkdownList inner = new MarkdownList(false,
                new Text.Plain("x"),
                new Text.Plain("y"));
        MarkdownList outer = new MarkdownList(false,
                new Text.Plain("a"),
                inner);
        assertEquals("* a\n\t* x\n\t* y", outer.toMarkdown());
    }

    @Test
    void testNestedOrderedListNumbersSkipNested() {
        MarkdownList inner = new MarkdownList(true,
                new Text.Plain("x"),
                new Text.Plain("y"));
        MarkdownList outer = new MarkdownList(true,
                new Text.Plain("a"),
                inner,
                new Text.Plain("b"));
        assertEquals("1. a\n\t1. x\n\t2. y\n2. b", outer.toMarkdown());
    }

    @Test
    void testItemWithBold() {
        MarkdownList list = new MarkdownList(false,
                new Text.Bold("important"),
                new Text.Plain("plain"));
        assertEquals("* **important**\n* plain", list.toMarkdown());
    }

    @Test
    void testEqualsSameContent() {
        MarkdownList l1 = new MarkdownList(false, new Text.Plain("a"));
        MarkdownList l2 = new MarkdownList(false, new Text.Plain("a"));
        assertEquals(l1, l2);
    }

    @Test
    void testEqualsDifferentOrdered() {
        MarkdownList l1 = new MarkdownList(true, new Text.Plain("a"));
        MarkdownList l2 = new MarkdownList(false, new Text.Plain("a"));
        assertNotEquals(l1, l2);
    }

    @Test
    void testEqualsDifferentItems() {
        MarkdownList l1 = new MarkdownList(false, new Text.Plain("a"));
        MarkdownList l2 = new MarkdownList(false, new Text.Plain("b"));
        assertNotEquals(l1, l2);
    }

    @Test
    void testEqualsNull() {
        MarkdownList list = new MarkdownList(false, new Text.Plain("a"));
        assertFalse(list.equals(null));
    }

    @Test
    void testEqualsSameReference() {
        MarkdownList list = new MarkdownList(false, new Text.Plain("a"));
        assertTrue(list.equals(list));
    }

    @Test
    void testToStringIsMarkdown() {
        MarkdownList list = new MarkdownList(false, new Text.Plain("a"));
        assertEquals("* a", list.toString());
    }
}