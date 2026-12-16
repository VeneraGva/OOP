package ru.nsu.gorlova;

/**
 * Enum оценки.
 */
public enum Grade {
    EXCELLENT(5),
    GOOD(4),
    SATISFACTORY(3),
    UNSATISFACTORY(2);

    /**
     * Поле значение оценки.
     */
    private final int value;

    /**
     * Конструктор оценки.
     *
     * @param value значение оценки
     */
    Grade(int value) {
        this.value = value;
    }

    /**
     * Метод получения значения оценки.
     *
     * @return значение оценки
     */
    public int getValue() {
        return value;
    }
}
