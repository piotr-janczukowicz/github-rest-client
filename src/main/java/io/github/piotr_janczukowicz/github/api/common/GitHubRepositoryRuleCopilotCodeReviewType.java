package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRuleCopilotCodeReviewType {
    COPILOT_CODE_REVIEW("copilot_code_review"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleCopilotCodeReviewType> VALUE_INDEX = EnumUtils.index(
            GitHubRepositoryRuleCopilotCodeReviewType.class, GitHubRepositoryRuleCopilotCodeReviewType::value);

    private final String value;

    GitHubRepositoryRuleCopilotCodeReviewType(final String value) {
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
    public static GitHubRepositoryRuleCopilotCodeReviewType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
