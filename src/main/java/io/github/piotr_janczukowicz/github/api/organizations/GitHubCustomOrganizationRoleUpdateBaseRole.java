package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubCustomOrganizationRoleUpdateBaseRole {
    NONE("none"),
    READ("read"),
    TRIAGE("triage"),
    WRITE("write"),
    MAINTAIN("maintain"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitHubCustomOrganizationRoleUpdateBaseRole> VALUE_INDEX = EnumUtils.index(
            GitHubCustomOrganizationRoleUpdateBaseRole.class, GitHubCustomOrganizationRoleUpdateBaseRole::value);

    private final String value;

    GitHubCustomOrganizationRoleUpdateBaseRole(final String value) {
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
    public static GitHubCustomOrganizationRoleUpdateBaseRole of(final String value) {
        return VALUE_INDEX.require(value, "custom organization role update base role");
    }
}
