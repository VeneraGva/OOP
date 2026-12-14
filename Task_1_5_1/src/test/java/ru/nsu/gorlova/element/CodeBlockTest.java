package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CodeBlockTest {

    @Test
    void testWithLanguage() {
        CodeBlock cb = new CodeBlock("java", "int x = 1;");
        assertEquals("```java\nint x = 1;\n```", cb.toMarkdown());
    }

    @Test
    void testWithoutLanguage() {
        CodeBlock cb = new CodeBlock("int x = 1;");
        assertEquals("```\nint x = 1;\n```", cb.toMarkdown());
    }

    @Test
    void testNoNullInOutput() {
        CodeBlock cb = new CodeBlock("code");
        assertFalse(cb.toMarkdown().contains("null"));
    }

    @Test
    void testMultilineCode() {
        CodeBlock cb = new CodeBlock("java", "int a = 1;\nint b = 2;");
        assertEquals("```java\nint a = 1;\nint b = 2;\n```", cb.toMarkdown());
    }

    @Test
    void testEmptyCode() {
        CodeBlock cb = new CodeBlock("java", "");
        assertEquals("```java\n\n```", cb.toMarkdown());
    }

    @Test
    void testLanguageAndCodeSameText() {
        CodeBlock cb = new CodeBlock("python", "print('hi')");
        assertEquals("```python\nprint('hi')\n```", cb.toMarkdown());
    }

    @Test
    void testEqualsSameFields() {
        CodeBlock a = new CodeBlock("java", "x");
        CodeBlock b = new CodeBlock("java", "x");
        assertEquals(a, b);
    }

    @Test
    void testEqualsDifferentLanguage() {
        CodeBlock a = new CodeBlock("java", "x");
        CodeBlock b = new CodeBlock("python", "x");
        assertNotEquals(a, b);
    }

    @Test
    void testEqualsDifferentCode() {
        CodeBlock a = new CodeBlock("java", "x");
        CodeBlock b = new CodeBlock("java", "y");
        assertNotEquals(a, b);
    }

    @Test
    void testEqualsWithAndWithoutLanguage() {
        CodeBlock with = new CodeBlock("java", "x");
        CodeBlock without = new CodeBlock("x");
        assertNotEquals(with, without);
    }

    @Test
    void testEqualsNull() {
        CodeBlock cb = new CodeBlock("java", "x");
        assertFalse(cb.equals(null));
    }

    @Test
    void testEqualsSameReference() {
        CodeBlock cb = new CodeBlock("java", "x");
        assertTrue(cb.equals(cb));
    }

    @Test
    void testToStringIsMarkdown() {
        CodeBlock cb = new CodeBlock("java", "int x = 1;");
        assertEquals("```java\nint x = 1;\n```", cb.toString());
    }
}