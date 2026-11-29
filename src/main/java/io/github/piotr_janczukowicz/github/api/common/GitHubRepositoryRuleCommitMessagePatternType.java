package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRuleCommitMessagePatternType {
    COMMIT_MESSAGE_PATTERN("commit_message_pattern"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleCommitMessagePatternType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubRepositoryRuleCommitMessagePatternType.class,
                    GitHubRepositoryRuleCommitMessagePatternType::value);

    private final String value;

    GitHubRepositoryRuleCommitMessagePatternType(final String value) {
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
    public static GitHubRepositoryRuleCommitMessagePatternType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
