package ru.nsu.gorlova;

/**
 * Абстрактный класс элемент.
 */
public abstract class Element {

    /**
     * Метод записывающий элемент в текст в формате Markdown.
     *
     * @return строка в формате Markdown
     */
    public abstract String toMarkdown();

    /**
     * Метод сравнения объектов.
     *
     * @param o   the reference object with which to compare.
     * @return правду, если объекты равны, и ложь иначе
     */
    @Override
    public abstract boolean equals(Object o);

    /**
     * Метод записывающий объект в строку.
     *
     * @return строку
     */
    @Override
    public String toString() {
        return this.toMarkdown();
    }
}
