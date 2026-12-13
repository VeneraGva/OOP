package ru.nsu.gorlova.element;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс таблицы.
 */
public class Table extends Element {

    /**
     * Константа левого выравнивания.
     */
    public static final Alignment ALIGN_LEFT = Alignment.LEFT;

    /**
     * Константа правого выравнивания.
     */
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;

    /**
     * Константа центрального выравнивания.
     */
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;

    /**
     * Список выравниваний.
     */
    private final List<Alignment> alignments;

    /**
     * Список заголовков.
     */
    private final List<Element> header;

    /**
     * Таблица.
     */
    private final List<List<Element>> rows;

    /**
     * Конструктор таблицы.
     *
     * @param builder билдер таблицы
     */
    private Table(Builder builder) {
        this.alignments = builder.alignments;
        this.header = builder.header;
        this.rows = builder.rows;
    }

    /**
     * Enum выравниваний.
     */
    public enum Alignment {
        RIGHT,
        CENTER,
        LEFT
    }

    /**
     * Вложенный класс билдер.
     */
    public static class Builder {

        /**
         * Список выравниваний.
         */
        private List<Alignment> alignments;

        /**
         * Лимит строк.
         */
        private int rowLimit;

        /**
         * Количество столбцов.
         */
        private int column;

        /**
         * Список заголовков.
         */
        private List<Element> header;

        /**
         * Таблица.
         */
        private final List<List<Element>> rows;

        /**
         * Конструктор.
         */
        public Builder() {
            this.alignments = new ArrayList<>();
            this.rowLimit = -1;
            this.column = 0;
            this.header = new ArrayList<>();
            this.rows = new ArrayList<>();
        }

        /**
         * Метод получающие выравнивания.
         *
         * @param aligns выравнивания
         * @return текущий билдер
         */
        public Builder withAlignments(Alignment... aligns) {
            this.alignments = new ArrayList<>(Arrays.asList(aligns));
            while (this.column != 0 && this.column < this.alignments.size()) {
                this.header.add(new Text.Plain(""));
                this.column++;
            }
            return this;
        }

        /**
         * Метод установления лимита строк.
         *
         * @param rowLimit лимит строк
         * @return текущий билдер
         */
        public Builder withRowLimit(int rowLimit) {
            if (rowLimit > 1) {
                this.rowLimit = rowLimit;
            }
            else {
                System.out.print("The limit is too small!\n");
            }
            return this;
        }

        /**
         * Метод добавление строки.
         *
         * @param cells клетки строки
         * @return текущий билдер
         */
        public Builder addRow(Object... cells) {
            if (rowLimit - 1 == rows.size()) {
                return this;
            }
            List<Element> row = new ArrayList<>();
            for (Object cell : cells) {
                row.add(cell instanceof Element ?
                        (Element) cell : new Text.Plain(String.valueOf(cell)));
            }
            if (this.header.isEmpty()) {
                this.header = row;
                this.column = header.size();
                while (this.column < this.alignments.size()) {
                    this.header.add(new Text.Plain(""));
                    this.column++;
                }
                while (this.column > this.alignments.size()) {
                    this.alignments.add(Alignment.LEFT);
                }
                return this;
            }
            while (this.column > row.size()) {
                row.add(new Text.Plain(""));
            }
            if (row.size() > this.column) {
                this.column = row.size();
                while (this.column > this.header.size()) {
                    this.header.add(new Text.Plain(""));
                }
                while (this.column > this.alignments.size()) {
                    this.alignments.add(Alignment.LEFT);
                }
            }
            rows.add(row);
            return this;
        }

        /**
         * Метод преобразующий билдер в таблицу.
         *
         * @return таблицу
         */
        public Table build() {
            return new Table(this);
        }
    }

    /**
     * Метод записывающий элемент в текст в формате Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        sb.append("|");
        for (Element name : header) {
            sb.append(" ").append(name).append(" |");
        }
        sb.append("\n|");
        for (Alignment alignment : alignments) {
            if (alignment == Alignment.RIGHT) {
                sb.append(" -----: |");
            } else if (alignment == Alignment.CENTER) {
                sb.append(" :----: |");
            } else {
                sb.append(" ------ |");
            }
        }
        for (List<Element> row : rows) {
            sb.append("\n|");
            for (Element s : row) {
                sb.append(" ").append(s).append(" |");
            }
        }
        return sb.toString();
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
        return Objects.equals(rows, ((Table) o).rows)
                && Objects.equals(header, ((Table) o).header)
                && Objects.equals(alignments, ((Table) o).alignments);
    }
}