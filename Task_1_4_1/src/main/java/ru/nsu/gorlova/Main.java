package ru.nsu.gorlova;

import java.util.ArrayList;
import java.util.List;

/**
 * Main класс.
 */
public class Main {

    /**
     * Точка входа.
     */
    public static void main(String[] args) {
        RecordBook book = new RecordBook(new ArrayList<>());
        book.addSession(List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Physics", AssessmentType.EXAM, Grade.GOOD)));
        book.addSession(List.of(
                new Subject("History", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Philosophy", AssessmentType.EXAM, Grade.GOOD)));
        book.setVkrGrade(Grade.EXCELLENT);
        System.out.println("Average grade: " + book.getAverageGrade());
        System.out.println("Transfer to budget: " + book.possibilitySwitchingBudget());
        System.out.println("Increased scholarship: " + book.opportunitiesIncreasedScholarship());
        System.out.println("Scholarship: " + book.opportunitiesScholarship());
        System.out.println("Red diploma: " + book.opportunitiesRedDiploma());
    }
}