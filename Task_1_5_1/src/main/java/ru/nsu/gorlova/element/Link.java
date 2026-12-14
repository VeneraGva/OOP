package ru.nsu.gorlova.element;

import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс ссылки.
 */
public class Link extends Element {

    /**
     * Поле с названием ссылки.
     */
    private final String name;

    /**
     * Поле с содержимой ссылкой.
     */
    private final String link;

    /**
     * Конструктор класса.
     *
     * @param name название строки
     * @param link содержимая ссылка
     */
    public Link(String name, String link) {
        this.name = name;
        this.link = link;
    }

    /**
     * Метод записывающий элемент в текст в формате Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return "[" + name + "]" + "(" + link + ")";
    }

    /**
     * Метод сравнения объектов.
     *
     * @param o   the reference object with which to compare.
     * @return правду, если объекты равны, и ложь иначе
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        return Objects.equals(link, ((Link) o).link)
                && Objects.equals(name, ((Link) o).name);
    }
}
