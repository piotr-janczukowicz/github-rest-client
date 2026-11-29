package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDismissReviewEvent {
    DISMISS("DISMISS");

    private static final EnumUtils.ValueIndex<GitHubDismissReviewEvent> VALUE_INDEX =
            EnumUtils.index(GitHubDismissReviewEvent.class, GitHubDismissReviewEvent::value);

    private final String value;

    GitHubDismissReviewEvent(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubDismissReviewEvent of(final String value) {
        return VALUE_INDEX.require(value, "dismiss review event");
    }
}
