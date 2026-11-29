package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubForkPrContributorApprovalPolicy {
    FIRST_TIME_CONTRIBUTORS_NEW_TO_GITHUB("first_time_contributors_new_to_github"),
    FIRST_TIME_CONTRIBUTORS("first_time_contributors"),
    ALL_EXTERNAL_CONTRIBUTORS("all_external_contributors"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubForkPrContributorApprovalPolicy> VALUE_INDEX =
            EnumUtils.index(GitHubForkPrContributorApprovalPolicy.class, GitHubForkPrContributorApprovalPolicy::value);

    private final String value;

    GitHubForkPrContributorApprovalPolicy(final String value) {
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
    public static GitHubForkPrContributorApprovalPolicy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
