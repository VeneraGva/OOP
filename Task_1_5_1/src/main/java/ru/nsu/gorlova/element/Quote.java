package ru.nsu.gorlova.element;

import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс цитаты.
 */
public class Quote extends Element {

    /**
     * Поле с содержимого элемента.
     */
    private final Element content;

    /**
     * Конструктор класса.
     *
     * @param content содержимого элемента
     */
    public Quote(Element content) {
        this.content = content;
    }

    /**
     * Метод записывающий элемент в текст в формате Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return "> " + content.toMarkdown().replace("\n", "\n> ");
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
        return Objects.equals(content, ((Quote) o).content);
    }
}
