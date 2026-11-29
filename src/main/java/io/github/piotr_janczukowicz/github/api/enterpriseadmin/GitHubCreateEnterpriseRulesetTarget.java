package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubCreateEnterpriseRulesetTarget {
    BRANCH("branch"),
    TAG("tag"),
    PUSH("push"),
    REPOSITORY("repository");

    private static final EnumUtils.ValueIndex<GitHubCreateEnterpriseRulesetTarget> VALUE_INDEX =
            EnumUtils.index(GitHubCreateEnterpriseRulesetTarget.class, GitHubCreateEnterpriseRulesetTarget::value);

    private final String value;

    GitHubCreateEnterpriseRulesetTarget(final String value) {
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
    public static GitHubCreateEnterpriseRulesetTarget of(final String value) {
        return VALUE_INDEX.require(value, "create enterprise ruleset target");
    }
}
