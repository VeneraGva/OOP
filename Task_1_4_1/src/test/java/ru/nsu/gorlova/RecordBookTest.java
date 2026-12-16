package ru.nsu.gorlova;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class RecordBookTest {

    private static final double EPS = 1e-9;

    @Test
    void addSessionAppendsSessionToEnd() {
        RecordBook book = new RecordBook(new ArrayList<>());
        List<Subject> first = List.of(new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT));
        List<Subject> second = List.of(new Subject("Physics", AssessmentType.EXAM, Grade.GOOD));

        book.addSession(first);
        book.addSession(second);

        assertEquals(2, book.getSessions().size());
        assertEquals(first, book.getSessions().get(0));
        assertEquals(second, book.getSessions().get(1));
    }

    @Test
    void vkrGradeIsNullUntilSet() {
        RecordBook book = new RecordBook(new ArrayList<>());

        assertNull(book.getVkrGrade());

        book.setVkrGrade(Grade.EXCELLENT);
        assertEquals(Grade.EXCELLENT, book.getVkrGrade());
    }

    @Test
    void averageGradeOfEmptyBookIsZero() {
        RecordBook book = new RecordBook(new ArrayList<>());
        assertEquals(0.0, book.getAverageGrade(), EPS);
    }

    @Test
    void averageGradeCountsSubjectsFromAllSessions() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Physics", AssessmentType.EXAM, Grade.GOOD));
        List<Subject> second = List.of(
                new Subject("History", AssessmentType.GRADED_PASS, Grade.SATISFACTORY));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));

        assertEquals(4.0, book.getAverageGrade(), EPS);
    }

    @Test
    void transferImpossibleIfFewerThanTwoSessions() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first)));

        assertFalse(book.possibilitySwitchingBudget());
    }

    @Test
    void transferImpossibleIfSatisfactoryOnExamInLastTwoSessions() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT));
        List<Subject> second = List.of(
                new Subject("Physics", AssessmentType.EXAM, Grade.SATISFACTORY));
        List<Subject> third = List.of(
                new Subject("History", AssessmentType.EXAM, Grade.GOOD));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second, third)));

        assertFalse(book.possibilitySwitchingBudget());
    }

    @Test
    void transferPossibleIfSatisfactoryOnlyOnGradedPass() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.GOOD));
        List<Subject> second = List.of(
                new Subject("Physics", AssessmentType.GRADED_PASS, Grade.SATISFACTORY));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));

        assertTrue(book.possibilitySwitchingBudget());
    }

    @Test
    void transferIgnoresSessionsBeforeLastTwo() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.SATISFACTORY));
        List<Subject> second = List.of(
                new Subject("Physics", AssessmentType.EXAM, Grade.GOOD));
        List<Subject> third = List.of(
                new Subject("History", AssessmentType.EXAM, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second, third)));

        assertTrue(book.possibilitySwitchingBudget());
    }

    @Test
    void noScholarshipForEmptyBook() {
        RecordBook book = new RecordBook(new ArrayList<>());

        assertFalse(book.opportunitiesIncreasedScholarship());
        assertFalse(book.opportunitiesScholarship());
    }

    @Test
    void increasedScholarshipIfLastSessionAllExcellent() {
        List<Subject> last = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Physics", AssessmentType.GRADED_PASS, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(last)));

        assertTrue(book.opportunitiesIncreasedScholarship());
        assertFalse(book.opportunitiesScholarship());
    }

    @Test
    void regularScholarshipIfLastSessionOnlyGoodAndExcellent() {
        List<Subject> last = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.GOOD),
                new Subject("Physics", AssessmentType.EXAM, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(last)));

        assertFalse(book.opportunitiesIncreasedScholarship());
        assertTrue(book.opportunitiesScholarship());
    }

    @Test
    void noScholarshipIfLastSessionHasSatisfactory() {
        List<Subject> last = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.GOOD),
                new Subject("Physics", AssessmentType.EXAM, Grade.SATISFACTORY));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(last)));

        assertFalse(book.opportunitiesIncreasedScholarship());
        assertFalse(book.opportunitiesScholarship());
    }

    @Test
    void redDiplomaImpossibleWithoutVkrGrade() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT));
        List<Subject> second = List.of(
                new Subject("Physics", AssessmentType.EXAM, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));

        assertFalse(book.opportunitiesRedDiploma());
    }

    @Test
    void redDiplomaImpossibleIfVkrNotExcellent() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT));
        List<Subject> second = List.of(
                new Subject("Physics", AssessmentType.EXAM, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));
        book.setVkrGrade(Grade.GOOD);

        assertFalse(book.opportunitiesRedDiploma());
    }

    @Test
    void redDiplomaImpossibleIfSatisfactoryAnywhere() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Physics", AssessmentType.EXAM, Grade.SATISFACTORY));
        List<Subject> second = List.of(
                new Subject("History", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("PE", AssessmentType.GRADED_PASS, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));
        book.setVkrGrade(Grade.EXCELLENT);

        assertFalse(book.opportunitiesRedDiploma());
    }

    @Test
    void redDiplomaPossibleWithExactly75PercentExcellent() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Physics", AssessmentType.EXAM, Grade.EXCELLENT));
        List<Subject> second = List.of(
                new Subject("History", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Philosophy", AssessmentType.EXAM, Grade.GOOD));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));
        book.setVkrGrade(Grade.EXCELLENT);

        assertTrue(book.opportunitiesRedDiploma());
    }

    @Test
    void redDiplomaImpossibleBelow75PercentExcellent() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Physics", AssessmentType.EXAM, Grade.GOOD));
        List<Subject> second = List.of(
                new Subject("History", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("Philosophy", AssessmentType.EXAM, Grade.GOOD));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));
        book.setVkrGrade(Grade.EXCELLENT);

        assertFalse(book.opportunitiesRedDiploma());
    }

    @Test
    void redDiplomaCountsOnlyLastGradePerSubject() {
        List<Subject> first = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.GOOD),
                new Subject("Physics", AssessmentType.EXAM, Grade.EXCELLENT));
        List<Subject> second = List.of(
                new Subject("Math", AssessmentType.EXAM, Grade.EXCELLENT),
                new Subject("History", AssessmentType.EXAM, Grade.GOOD),
                new Subject("Philosophy", AssessmentType.EXAM, Grade.EXCELLENT));

        RecordBook book = new RecordBook(new ArrayList<>(List.of(first, second)));
        book.setVkrGrade(Grade.EXCELLENT);

        assertTrue(book.opportunitiesRedDiploma());
    }
}