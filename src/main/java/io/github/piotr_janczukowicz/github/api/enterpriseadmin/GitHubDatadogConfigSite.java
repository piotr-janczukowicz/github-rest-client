package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubDatadogConfigSite {
    US("US"),
    US3("US3"),
    US5("US5"),
    EU1("EU1"),
    US1_FED("US1-FED"),
    AP1("AP1");

    private static final EnumUtils.ValueIndex<GitHubDatadogConfigSite> VALUE_INDEX =
            EnumUtils.index(GitHubDatadogConfigSite.class, GitHubDatadogConfigSite::value);

    private final String value;

    GitHubDatadogConfigSite(final String value) {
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
    public static GitHubDatadogConfigSite of(final String value) {
        return VALUE_INDEX.require(value, "datadog config site");
    }
}
