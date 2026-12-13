package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void testCheckedTask() {
        Task t = new Task(true, "купить хлеб");
        assertEquals("- [x] купить хлеб", t.toMarkdown());
    }

    @Test
    void testUncheckedTask() {
        Task t = new Task(false, "помыть посуду");
        assertEquals("- [ ] помыть посуду", t.toMarkdown());
    }

    @Test
    void testCheckedHasSpaceInsideBrackets() {
        Task t = new Task(false, "x");
        assertTrue(t.toMarkdown().startsWith("- [ ]"));
    }

    @Test
    void testEqualsSameCheckedSameContent() {
        assertEquals(new Task(true, "a"), new Task(true, "a"));
        assertEquals(new Task(false, "a"), new Task(false, "a"));
    }

    @Test
    void testEqualsDifferentChecked() {
        assertNotEquals(new Task(true, "a"), new Task(false, "a"));
    }

    @Test
    void testEqualsDifferentContent() {
        assertNotEquals(new Task(true, "a"), new Task(true, "b"));
    }

    @Test
    void testEqualsNull() {
        assertFalse(new Task(true, "a").equals(null));
    }

    @Test
    void testEqualsSameReference() {
        Task t = new Task(true, "a");
        assertTrue(t.equals(t));
    }

    @Test
    void testToStringIsMarkdown() {
        assertEquals("- [x] hello", new Task(true, "hello").toString());
    }

    @Test
    void testEmptyContent() {
        Task t = new Task(true, "");
        assertEquals("- [x] ", t.toMarkdown());
    }
}