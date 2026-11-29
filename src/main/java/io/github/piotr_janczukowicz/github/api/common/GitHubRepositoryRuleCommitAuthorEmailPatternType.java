package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRuleCommitAuthorEmailPatternType {
    COMMIT_AUTHOR_EMAIL_PATTERN("commit_author_email_pattern"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleCommitAuthorEmailPatternType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubRepositoryRuleCommitAuthorEmailPatternType.class,
                    GitHubRepositoryRuleCommitAuthorEmailPatternType::value);

    private final String value;

    GitHubRepositoryRuleCommitAuthorEmailPatternType(final String value) {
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
    public static GitHubRepositoryRuleCommitAuthorEmailPatternType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
