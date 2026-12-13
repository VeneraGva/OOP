package ru.nsu.gorlova.element;

import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Клас заголовка.
 */
public class Heading {

    /**
     * Класс заголовка H1.
     */
    public static class H1 extends Element {
        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public H1(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "# " + content;
        }

        /**
         * Метод сравнения объектов.
         *
         * @param o the reference object with which to compare.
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
            return Objects.equals(content, ((H1) o).content);
        }
    }

    /**
     * Класс заголовка H2.
     */
    public static class H2 extends Element {
        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public H2(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "## " + content;
        }

        /**
         * Метод сравнения объектов.
         *
         * @param o the reference object with which to compare.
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
            return Objects.equals(content, ((H2) o).content);
        }
    }

    /**
     * Класс заголовка H3.
     */
    public static class H3 extends Element {
        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public H3(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "### " + content;
        }

        /**
         * Метод сравнения объектов.
         *
         * @param o the reference object with which to compare.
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
            return Objects.equals(content, ((H3) o).content);
        }
    }

    /**
     * Класс заголовка H4.
     */
    public static class H4 extends Element {
        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public H4(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "#### " + content;
        }

        /**
         * Метод сравнения объектов.
         *
         * @param o the reference object with which to compare.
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
            return Objects.equals(content, ((H4) o).content);
        }
    }

    /**
     * Класс заголовка H5.
     */
    public static class H5 extends Element {
        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public H5(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "##### " + content;
        }

        /**
         * Метод сравнения объектов.
         *
         * @param o the reference object with which to compare.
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
            return Objects.equals(content, ((H5) o).content);
        }
    }

    /**
     * Класс заголовка H6.
     */
    public static class H6 extends Element {
        /**
         * Поле с содержимой строкой.
         */
        private final String content;

        /**
         * Конструктор класса.
         *
         * @param content содержимая строка
         */
        public H6(String content) {
            this.content = content;
        }

        /**
         * Метод записывающий элемент в текст в формате Markdown.
         *
         * @return строка в формате Markdown
         */
        @Override
        public String toMarkdown() {
            return "###### " + content;
        }

        /**
         * Метод сравнения объектов.
         *
         * @param o the reference object with which to compare.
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
            return Objects.equals(content, ((H6) o).content);
        }
    }
}
