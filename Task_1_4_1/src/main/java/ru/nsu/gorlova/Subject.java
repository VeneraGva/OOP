package ru.nsu.gorlova;

/**
 * Класс предмета.
 */
public class Subject {

    /**
     * Поле названия предмета.
     */
    private final String name;

    /**
     * Поле типа оценивания.
     */
    private final AssessmentType type;

    /**
     * Поле оценки.
     */
    private Grade grade;

    /**
     * Конструктор предмета.
     *
     * @param name название предмета
     * @param type тип оценивания
     * @param grade оценка
     */
    public Subject(String name, AssessmentType type, Grade grade) {
        this.name = name;
        this.type = type;
        this.grade = grade;
    }

    /**
     * Метод получения названия предмета.
     *
     * @return название предмета
     */
    public String getName() {
        return name;
    }

    /**
     * Метод получения типа оценивания.
     *
     * @return тип оценивания
     */
    public AssessmentType getType() {
        return type;
    }

    /**
     * Метод получения оценки по предмету.
     *
     * @return оценка по предмету
     */
    public Grade getGrade() {
        return grade;
    }

    /**
     * Метод изменения оценки по предмету.
     * Может происходить при пересдаче.
     *
     * @param grade оценка по предмету
     */
    public void setGrade(Grade grade) {
        this.grade = grade;
    }
}
