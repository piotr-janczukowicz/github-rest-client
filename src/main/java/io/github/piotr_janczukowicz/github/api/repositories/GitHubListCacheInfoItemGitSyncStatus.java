package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
public enum GitHubListCacheInfoItemGitSyncStatus {
    OFFLINE("offline"),
    INACTIVE("inactive"),
    IN_SYNC("in_sync"),
    NOT_IN_SYNC("not_in_sync"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubListCacheInfoItemGitSyncStatus> VALUE_INDEX =
            EnumUtils.index(GitHubListCacheInfoItemGitSyncStatus.class, GitHubListCacheInfoItemGitSyncStatus::value);

    private final String value;

    GitHubListCacheInfoItemGitSyncStatus(final String value) {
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
    public static GitHubListCacheInfoItemGitSyncStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
