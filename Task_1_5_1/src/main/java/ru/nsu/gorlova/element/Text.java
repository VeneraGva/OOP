package ru.nsu.gorlova.element;

import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс текст.
 */
public class Text {

    /**
     * Вложенный класс пустого текста.
     */
    public static class Plain extends Element {

        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public Plain(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return content;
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
            return Objects.equals(content, ((Plain) o).content);
        }
    }

    /**
     * Вложенный класс жирного текста.
     */
    public static class Bold extends Element {

        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public Bold(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "**" + content + "**";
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
            return Objects.equals(content, ((Bold) o).content);
        }
    }

    /**
     * Вложенный класс курсивного текста.
     */
    public static class Italic extends Element {

        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public Italic(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "*" + content + "*";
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
            return Objects.equals(content, ((Italic) o).content);
        }
    }

    /**
     * Вложенный класс жирного курсивного текста.
     */
    public static class BoldItalic extends Element {

        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public BoldItalic(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "***" + content + "***";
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
            return Objects.equals(content, ((BoldItalic) o).content);
        }
    }

    /**
     * Вложенный класс зачеркнутого текста.
     */
    public static class Strikethrough extends Element {

        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public Strikethrough(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "~~" + content + "~~";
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
            return Objects.equals(content, ((Strikethrough) o).content);
        }
    }

    /**
     * Вложенный класс текста кода.
     */
    public static class Code extends Element {

        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public Code(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "`" + content + "`";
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
            return Objects.equals(content, ((Code) o).content);
        }
    }
}
