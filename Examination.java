class Examination {

    void calculateResult() {
        System.out.println("General Examination");
    }

    static void examType() {
        System.out.println("General Exam");
    }
}

class TheoryExamination extends Examination {

    @Override
    void calculateResult() {
        System.out.println("Theory Result: " + (80 * 0.80 + 90 * 0.20));
    }

    static void examType() {
        System.out.println("Theory Exam");
    }
}

class PracticalExamination extends Examination {

    @Override
    void calculateResult() {
        System.out.println("Practical Result: " + (90 * 0.60 + 80 * 0.40));
    }
}

class ProjectExamination extends Examination {

    @Override
    void calculateResult() {
        System.out.println("Project Result: " + (85 * 0.70 + 90 * 0.30));
    }
}

public class Main {

    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination e : exams) {
            e.calculateResult();
        }

        Examination e = new TheoryExamination();

        e.examType();
        TheoryExamination.examType();
    }
}
