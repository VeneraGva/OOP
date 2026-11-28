package ru.nsu.gorlova;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Класс зачетной книжки.
 */
public class RecordBook {

    /**
     * Поле списка сессий, которые представляют собой список предметов.
     */
    private final List<List<Subject>> sessions;

    /**
     * Поле оценки защиты ВКР.
     */
    private Grade vkrGrade;

    /**
     * Конструктор зачетной книжки.
     *
     * @param sessions список сессий
     */
    public RecordBook(List<List<Subject>> sessions) {
        this.sessions = sessions;
    }

    /**
     * Метод получения списка сессий.
     *
     * @return список сессий
     */
    public List<List<Subject>> getSessions() {
        return sessions;
    }

    /**
     * Метод добавления сессии.
     *
     * @param session добавленная сессия
     */
    public void addSession(List<Subject> session) {
        this.sessions.add(session);
    }

    /**
     * Метод получения оценки за защиту ВКР.
     *
     * @return оценка за защиту ВКР
     */
    public Grade getVkrGrade() {
        return vkrGrade;
    }

    /**
     * Метод для установления оценки за защиту ВКР.
     *
     * @param vkrGrade оценка за защиту ВКР
     */
    public void setVkrGrade(Grade vkrGrade) {
        this.vkrGrade = vkrGrade;
    }

    /**
     * Метод получения среднего балла.
     *
     * @return средний балл зачетной книжки
     */
    public double getAverageGrade() {
        return sessions.stream()
                .flatMap(List::stream)
                .mapToInt(subject -> subject.getGrade().getValue())
                .average()
                .orElse(0.0);
    }

    /**
     * Метод проверяющий возможность перехода на бюджет.
     *
     * @return {@code true}, если переход на бюджет возможен, и {@code false}, если не возможен
     */
    public boolean possibilitySwitchingBudget() {
        if (sessions.size() < 2) {
            return false;
        }
        List<List<Subject>> lastTwoSessions = sessions.subList(
                sessions.size() - 2,
                sessions.size());
        return lastTwoSessions.stream()
                .flatMap(List::stream)
                .filter(subject -> subject.getType() == AssessmentType.EXAM)
                .allMatch(subject -> subject.getGrade().getValue() > 3);
    }

    /**
     * Метод проверяющий возможность получения повышенной стипендии.
     *
     * @return {@code true}, если повышенная стипендия возможна, и {@code false}, если не возможна
     */
    public boolean opportunitiesIncreasedScholarship() {
        if (sessions.isEmpty()) {
            return false;
        }
        List<Subject> currentSemester = sessions.getLast();
        return currentSemester.stream().allMatch(subject -> subject.getGrade().getValue() > 4);
    }

    /**
     * Метод проверяющий возможность получения обычной стипендии.
     *
     * @return {@code true}, если обычная стипендия возможна, и {@code false}, если не возможна
     */
    public boolean opportunitiesScholarship() {
        if (sessions.isEmpty() || opportunitiesIncreasedScholarship()) {
            return false;
        }
        List<Subject> currentSemester = sessions.getLast();
        return currentSemester.stream().allMatch(subject -> subject.getGrade().getValue() > 3);
    }

    /**
     * Метод проверяющий возможность получения красного диплома.
     *
     * @return {@code true}, если красный диплом возможен, и {@code false}, если не возможен
     */
    public boolean opportunitiesRedDiploma() {
        if (vkrGrade == null || vkrGrade.getValue() != 5) {
            return false;
        }
        if (!sessions.stream()
                .allMatch(session -> session.stream()
                        .allMatch(subject -> subject.getGrade().getValue() > 3))) {
            return false;
        }
        Map<String, Subject> finalGrades = sessions.stream()
                .flatMap(List::stream)
                .collect(Collectors.toMap(
                        Subject::getName,
                        subject -> subject,
                        (existing, replacement) -> replacement));
        long counter = finalGrades.size();
        long counterExcellent = finalGrades.values().stream()
                .filter(subject -> subject.getGrade().getValue() == 5)
                .count();
        return counterExcellent >= counter * 0.75;
    }
}
