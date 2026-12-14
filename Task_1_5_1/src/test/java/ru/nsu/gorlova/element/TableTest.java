package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TableTest {

    @Test
    void testExampleFromTask() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random")
                .addRow(1, new Text.Bold("8"))
                .addRow(2, 2)
                .addRow(3, 3)
                .addRow(4, new Text.Bold("6"))
                .addRow(5, 3)
                .build();

        String expected = "| Index | Random |\n"
                + "| -----: | ------ |\n"
                + "| 1 | **8** |\n"
                + "| 2 | 2 |\n"
                + "| 3 | 3 |\n"
                + "| 4 | **6** |\n"
                + "| 5 | 3 |";

        assertEquals(expected, table.toMarkdown());
    }

    @Test
    void testEmptyTable() {
        Table table = new Table.Builder().build();
        assertEquals("|\n|", table.toMarkdown());
    }

    @Test
    void testSingleColumn() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("Name")
                .addRow("Alice")
                .build();

        String expected = "| Name |\n"
                + "| ------ |\n"
                + "| Alice |";

        assertEquals(expected, table.toMarkdown());
    }

    @Test
    void testAlignments() {
        Table right = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT)
                .addRow("A")
                .build();
        assertTrue(right.toMarkdown().contains("-----:"));

        Table center = new Table.Builder()
                .withAlignments(Table.ALIGN_CENTER)
                .addRow("A")
                .build();
        assertTrue(center.toMarkdown().contains(":----:"));

        Table left = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .build();
        assertTrue(left.toMarkdown().contains("------"));
    }

    @Test
    void testBuilderChaining() {
        Table.Builder builder = new Table.Builder();
        Table.Builder returned = builder
                .withAlignments(Table.ALIGN_LEFT)
                .withRowLimit(5)
                .addRow("a");
        assertEquals(builder, returned);
    }

    @Test
    void testRowLimit() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .withRowLimit(3)
                .addRow("H")
                .addRow(1)
                .addRow(2)
                .addRow(3)
                .addRow(4)
                .build();

        String md = table.toMarkdown();
        assertFalse(md.contains("| 3 |"));
        assertFalse(md.contains("| 4 |"));
    }

    @Test
    void testElementCell() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("Col")
                .addRow(new Text.Bold("bold"))
                .addRow(new Text.Italic("italic"))
                .build();

        String md = table.toMarkdown();
        assertTrue(md.contains("**bold**"));
        assertTrue(md.contains("*italic*"));
    }

    @Test
    void testMixedCells() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT, Table.ALIGN_LEFT)
                .addRow("A", "B")
                .addRow(1, "text")
                .addRow(new Text.Bold("x"), 2)
                .build();

        String md = table.toMarkdown();
        assertTrue(md.contains("| 1 | text |"));
        assertTrue(md.contains("| **x** | 2 |"));
    }

    @Test
    void testEqualsSameTable() {
        Table t1 = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .addRow("A", "B")
                .addRow(1, 2)
                .build();

        Table t2 = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .addRow("A", "B")
                .addRow(1, 2)
                .build();

        assertEquals(t1, t2);
    }

    @Test
    void testEqualsDifferentHeaders() {
        Table t1 = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .build();

        Table t2 = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("B")
                .build();

        assertNotEquals(t1, t2);
    }

    @Test
    void testEqualsDifferentAlignments() {
        Table t1 = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .build();

        Table t2 = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT)
                .addRow("A")
                .build();

        assertNotEquals(t1, t2);
    }

    @Test
    void testEqualsDifferentRows() {
        Table t1 = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .addRow(1)
                .build();

        Table t2 = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .addRow(2)
                .build();

        assertNotEquals(t1, t2);
    }

    @Test
    void testEqualsNull() {
        Table t = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .build();

        assertFalse(t.equals(null));
    }

    @Test
    void testEqualsSameReference() {
        Table t = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("A")
                .build();

        assertTrue(t.equals(t));
    }

    @Test
    void testToStringIsMarkdown() {
        Table t = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow("X")
                .build();

        assertEquals(t.toMarkdown(), t.toString());
    }
}