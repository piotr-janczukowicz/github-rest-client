package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubGetCostCenterMembershipResourceType {
    USER("user"),
    REPOSITORY("repository"),
    ORGANIZATION("organization"),
    TEAM("team");

    private static final EnumUtils.ValueIndex<GitHubGetCostCenterMembershipResourceType> VALUE_INDEX = EnumUtils.index(
            GitHubGetCostCenterMembershipResourceType.class, GitHubGetCostCenterMembershipResourceType::value);

    private final String value;

    GitHubGetCostCenterMembershipResourceType(final String value) {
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
    public static GitHubGetCostCenterMembershipResourceType of(final String value) {
        return VALUE_INDEX.require(value, "get cost center membership resource type");
    }
}
