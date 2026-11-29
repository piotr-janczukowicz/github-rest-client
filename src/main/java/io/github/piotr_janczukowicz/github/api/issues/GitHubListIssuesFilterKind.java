package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubListIssuesFilterKind {
    ASSIGNED("assigned"),
    CREATED("created"),
    MENTIONED("mentioned"),
    SUBSCRIBED("subscribed"),
    REPOS("repos"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubListIssuesFilterKind> VALUE_INDEX =
            EnumUtils.index(GitHubListIssuesFilterKind.class, GitHubListIssuesFilterKind::value);

    private final String value;

    GitHubListIssuesFilterKind(final String value) {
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
    public static GitHubListIssuesFilterKind of(final String value) {
        return VALUE_INDEX.require(value, "list issues filter kind");
    }
}
