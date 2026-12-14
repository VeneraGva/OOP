package ru.nsu.gorlova.element;

import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс содового блока.
 */
public class CodeBlock extends Element {

    /**
     * Поле с языком кода.
     */
    private final String language;

    /**
     * Поле с кодом.
     */
    private final String code;

    /**
     * Конструктор класса.
     *
     * @param code код
     * @param language язык программирование кода
     */
    public CodeBlock(String language, String code) {
        this.code = code;
        this.language = language;
    }
    
    /**
     * Конструктор класса.
     *
     * @param code код
     */
    public CodeBlock(String code) {
        this.code = code;
        this.language = null;
    }

    /**
     * Метод записывающий элемент в текст в формате Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        return "```" + (language != null ? language : "") + "\n" + code + "\n```";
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
        return Objects.equals(language, ((CodeBlock) o).language)
                && Objects.equals(code, ((CodeBlock) o).code);
    }
}