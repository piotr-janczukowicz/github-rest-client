package io.github.piotr_janczukowicz.github.api.securityadvisories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubRepositoryAdvisoriesFilterState {
    TRIAGE("triage"),
    DRAFT("draft"),
    PUBLISHED("published"),
    CLOSED("closed");

    private static final EnumUtils.ValueIndex<GitHubRepositoryAdvisoriesFilterState> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryAdvisoriesFilterState.class, GitHubRepositoryAdvisoriesFilterState::value);

    private final String value;

    GitHubRepositoryAdvisoriesFilterState(final String value) {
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
    public static GitHubRepositoryAdvisoriesFilterState of(final String value) {
        return VALUE_INDEX.require(value, "repository advisories filter state");
    }
}
