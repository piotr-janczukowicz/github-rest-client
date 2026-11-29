package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectItemContentType {
    ISSUE("Issue"),
    PULL_REQUEST("PullRequest"),
    DRAFT_ISSUE("DraftIssue"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectItemContentType> VALUE_INDEX =
            EnumUtils.index(GitHubProjectItemContentType.class, GitHubProjectItemContentType::value);

    private final String value;

    GitHubProjectItemContentType(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubProjectItemContentType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
