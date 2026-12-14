package ru.nsu.gorlova.element;

import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс задачи.
 */
public class Task extends Element {

    /**
     * Поле показывающее выполнена ли задача.
     */
    private final boolean checked;

    /**
     * Поле с текстом задачи.
     */
    private final String content;

    /**
     * Конструктор класса.
     *
     * @param checked выполнена ли задача
     * @param content текст задачи
     */
    public Task(boolean checked, String content) {
        this.checked = checked;
        this.content = content;
    }

    /**
     * Метод записывающий элемент в текст в формате Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return "- [" + (checked ? "x] " : " ] ") + content;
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
        return Objects.equals(content, ((Task) o).content)
                && checked == ((Task) o).checked;
    }
}
