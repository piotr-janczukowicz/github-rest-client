package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRuleSuiteRuleEvaluationEnforcement {
    ACTIVE("active"),
    EVALUATE("evaluate"),
    DELETED_RULESET("deleted ruleset"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRuleSuiteRuleEvaluationEnforcement> VALUE_INDEX = EnumUtils.index(
            GitHubRuleSuiteRuleEvaluationEnforcement.class, GitHubRuleSuiteRuleEvaluationEnforcement::value);

    private final String value;

    GitHubRuleSuiteRuleEvaluationEnforcement(final String value) {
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
    public static GitHubRuleSuiteRuleEvaluationEnforcement of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
