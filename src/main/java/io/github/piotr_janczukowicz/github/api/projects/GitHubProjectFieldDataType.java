package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectFieldDataType {
    ASSIGNEES("assignees"),
    LINKED_PULL_REQUESTS("linked_pull_requests"),
    REVIEWERS("reviewers"),
    LABELS("labels"),
    MILESTONE("milestone"),
    REPOSITORY("repository"),
    TITLE("title"),
    TEXT("text"),
    SINGLE_SELECT("single_select"),
    NUMBER("number"),
    DATE("date"),
    ITERATION("iteration"),
    ISSUE_TYPE("issue_type"),
    PARENT_ISSUE("parent_issue"),
    SUB_ISSUES_PROGRESS("sub_issues_progress"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectFieldDataType> VALUE_INDEX =
            EnumUtils.index(GitHubProjectFieldDataType.class, GitHubProjectFieldDataType::value);

    private final String value;

    GitHubProjectFieldDataType(final String value) {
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
    public static GitHubProjectFieldDataType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
