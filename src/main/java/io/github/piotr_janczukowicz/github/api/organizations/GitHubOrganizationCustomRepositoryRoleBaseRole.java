package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
public enum GitHubOrganizationCustomRepositoryRoleBaseRole {
    READ("read"),
    TRIAGE("triage"),
    WRITE("write"),
    MAINTAIN("maintain"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrganizationCustomRepositoryRoleBaseRole> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationCustomRepositoryRoleBaseRole.class,
                    GitHubOrganizationCustomRepositoryRoleBaseRole::value);

    private final String value;

    GitHubOrganizationCustomRepositoryRoleBaseRole(final String value) {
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
    public static GitHubOrganizationCustomRepositoryRoleBaseRole of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
