package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRuleSuiteListResult {
    PASS("pass"),
    FAIL("fail"),
    BYPASS("bypass"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubRuleSuiteListResult> VALUE_INDEX =
            EnumUtils.index(GitHubRuleSuiteListResult.class, GitHubRuleSuiteListResult::value);

    private final String value;

    GitHubRuleSuiteListResult(final String value) {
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
    public static GitHubRuleSuiteListResult of(final String value) {
        return VALUE_INDEX.require(value, "rule suite list result");
    }
}
