package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPullRequestMergeMethod {
    MERGE("merge"),
    SQUASH("squash"),
    REBASE("rebase");

    private static final EnumUtils.ValueIndex<GitHubPullRequestMergeMethod> VALUE_INDEX =
            EnumUtils.index(GitHubPullRequestMergeMethod.class, GitHubPullRequestMergeMethod::value);

    private final String value;

    GitHubPullRequestMergeMethod(final String value) {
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
    public static GitHubPullRequestMergeMethod of(final String value) {
        return VALUE_INDEX.require(value, "pull request merge method");
    }
}
