package ru.nsu.gorlova.element;

import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс картинки.
 */
public class Image extends Element {

    /**
     * Поле с названием картинки.
     */
    private final String name;

    /**
     * Поле ссылка на картинку.
     */
    private final String link;

    /**
     * Конструктор класса.
     *
     * @param name название картинки
     * @param link ссылка на картинку
     */
    public Image(String name, String link) {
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
        return "![" + name + "](" + link + ")";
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
        return Objects.equals(link, ((Image) o).link)
                && Objects.equals(name, ((Image) o).name);
    }
}
