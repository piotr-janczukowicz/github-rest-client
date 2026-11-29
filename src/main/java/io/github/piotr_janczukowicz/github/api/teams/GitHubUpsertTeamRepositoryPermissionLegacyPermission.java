package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Deprecated
public enum GitHubUpsertTeamRepositoryPermissionLegacyPermission {
    PULL("pull"),
    MODERATE("moderate"),
    PUSH("push"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitHubUpsertTeamRepositoryPermissionLegacyPermission> VALUE_INDEX =
            EnumUtils.index(
                    GitHubUpsertTeamRepositoryPermissionLegacyPermission.class,
                    GitHubUpsertTeamRepositoryPermissionLegacyPermission::value);

    private final String value;

    GitHubUpsertTeamRepositoryPermissionLegacyPermission(final String value) {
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
    public static GitHubUpsertTeamRepositoryPermissionLegacyPermission of(final String value) {
        return VALUE_INDEX.require(value, "upsert team repository permission legacy permission");
    }
}
