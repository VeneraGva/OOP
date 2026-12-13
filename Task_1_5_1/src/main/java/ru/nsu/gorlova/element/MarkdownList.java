package ru.nsu.gorlova.element;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import ru.nsu.gorlova.Element;

/**
 * Класс список.
 */
public class MarkdownList extends Element {

    /**
     * Поле определяющее упорядоченный список или нет.
     */
    private boolean ordered;

    /**
     * Список элементов.
     */
    private List<Element> list;

    /**
     * Конструктор списка.
     *
     * @param ordered флаг упорядочения
     * @param items элементы
     */
    public MarkdownList(boolean ordered, Element... items) {
        this.ordered = ordered;
        this.list = new ArrayList<>(Arrays.asList(items));
    }

    /**
     * Метод записывающий элемент в текст в формате Markdown.
     *
     * @return строка в формате Markdown
     */
    @Override
    public String toMarkdown() {
        if (ordered) {
            int counter = 0;
            boolean flag = true;
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= list.size(); i++) {
                if (flag) {
                    flag = false;
                    if (list.getFirst() instanceof MarkdownList) {
                        counter++;
                        String eList = list.getFirst().toMarkdown();
                        sb.append("\t").append(eList.replace("\n", "\n\t"));
                    }
                    else {
                        sb.append("1. ").append(list.getFirst().toMarkdown());
                    }
                }
                else {
                    if (list.get(i - 1) instanceof MarkdownList) {
                        counter++;
                        String eList = list.get(i - 1).toMarkdown();
                        sb.append("\n\t").append(eList.replace("\n", "\n\t"));
                    }
                    else {
                        sb.append("\n").append(i - counter).append(". ").append(list.get(i - 1).toMarkdown());
                    }
                }
            }
            return sb.toString();
        }
        boolean flag = true;
        StringBuilder sb = new StringBuilder();
        for (Element e : list) {
            if (flag) {
                flag = false;
                if (e instanceof MarkdownList) {
                    String eList = e.toMarkdown();
                    sb.append("\t").append(eList.replace("\n", "\n\t"));
                }
                else {
                    sb.append("* ").append(e.toMarkdown());
                }
            }
            else {
                if (e instanceof MarkdownList) {
                    String eList = e.toMarkdown();
                    sb.append("\n\t").append(eList.replace("\n", "\n\t"));
                }
                else {
                    sb.append("\n").append("* ").append(e.toMarkdown());
                }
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
        return Objects.equals(list, ((MarkdownList) o).list)
                && Objects.equals(ordered, ((MarkdownList) o).ordered);
    }
}
