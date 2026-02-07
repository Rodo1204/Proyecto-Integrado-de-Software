package edu.ub.pis2324.projecte.presentation.domain.model;

public enum RatingText {
    VERY_BAD("Very Bad"),
    BAD("Bad"),
    REGULAR("Regular"),
    GOOD("Good"),
    VERY_GOOD("Very Good");

    private final String text;

    RatingText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}
