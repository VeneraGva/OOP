package ru.nsu.gorlova.element;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ImageTest {

    @Test
    void testSimpleImage() {
        Image img = new Image("cat", "cat.png");
        assertEquals("![cat](cat.png)", img.toMarkdown());
    }

    @Test
    void testEmptyAlt() {
        Image img = new Image("", "photo.jpg");
        assertEquals("![](photo.jpg)", img.toMarkdown());
    }

    @Test
    void testEmptyUrl() {
        Image img = new Image("alt", "");
        assertEquals("![alt]()", img.toMarkdown());
    }

    @Test
    void testUrlWithSpaces() {
        Image img = new Image("dog", "images/dog.png");
        assertEquals("![dog](images/dog.png)", img.toMarkdown());
    }

    @Test
    void testEqualsSameFields() {
        Image i1 = new Image("a", "u");
        Image i2 = new Image("a", "u");
        assertEquals(i1, i2);
    }

    @Test
    void testEqualsDifferentName() {
        Image i1 = new Image("a", "u");
        Image i2 = new Image("b", "u");
        assertNotEquals(i1, i2);
    }

    @Test
    void testEqualsDifferentUrl() {
        Image i1 = new Image("a", "u1");
        Image i2 = new Image("a", "u2");
        assertNotEquals(i1, i2);
    }

    @Test
    void testEqualsNull() {
        Image img = new Image("a", "u");
        assertFalse(img.equals(null));
    }

    @Test
    void testEqualsSameReference() {
        Image img = new Image("a", "u");
        assertTrue(img.equals(img));
    }

    @Test
    void testEqualsDifferentClass() {
        Image img = new Image("a", "u");
        Link link = new Link("a", "u");
        assertNotEquals(img, link);
    }

    @Test
    void testToStringIsMarkdown() {
        Image img = new Image("x", "y");
        assertEquals("![x](y)", img.toString());
    }
}