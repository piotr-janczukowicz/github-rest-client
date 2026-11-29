package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryActivityType {
    PUSH("push"),
    FORCE_PUSH("force_push"),
    BRANCH_DELETION("branch_deletion"),
    BRANCH_CREATION("branch_creation"),
    PR_MERGE("pr_merge"),
    MERGE_QUEUE_MERGE("merge_queue_merge"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryActivityType> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryActivityType.class, GitHubRepositoryActivityType::value);

    private final String value;

    GitHubRepositoryActivityType(final String value) {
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
    public static GitHubRepositoryActivityType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
