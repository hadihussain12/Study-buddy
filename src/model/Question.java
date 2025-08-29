package model;

public class Question {
    private String questionText;
    private String answerText;
    private String subject;           // NEW: Optional subject (e.g., "Biology")
    private String feedbackStatus;    // NEW: "Helpful", "Not Helpful", or null

    public Question(String questionText, String answerText) {
        this.questionText = questionText;
        this.answerText = answerText;
    }


    // Extended constructor (optional usage)
    public Question(String questionText, String answerText, String subject, String feedbackStatus) {
        this.questionText = questionText;
        this.answerText = answerText;
        this.subject = subject;
        this.feedbackStatus = feedbackStatus;
    }

    // Getters and Setters
    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getAnswerText() {
        return answerText;
    }

    public void setAnswerText(String answerText) {
        this.answerText = answerText;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getFeedbackStatus() {
        return feedbackStatus;
    }

    public void setFeedbackStatus(String feedbackStatus) {
        this.feedbackStatus = feedbackStatus;
    }

    @Override
    public String toString() {
        return "Q: " + questionText + "\nA: " + answerText +
                (subject != null ? "\nSubject: " + subject : "") +
                (feedbackStatus != null ? "\nFeedback: " + feedbackStatus : "");
    }
}
