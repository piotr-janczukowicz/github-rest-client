package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
public enum GitHubLiveMigrationListStatus {
    CREATED("created"),
    QUEUED("queued"),
    IN_PROGRESS("in_progress"),
    PAUSED("paused"),
    COMPLETED("completed"),
    FAILED("failed"),
    TERMINATED("terminated"),
    ALL("all");

    private static final EnumUtils.ValueIndex<GitHubLiveMigrationListStatus> VALUE_INDEX =
            EnumUtils.index(GitHubLiveMigrationListStatus.class, GitHubLiveMigrationListStatus::value);

    private final String value;

    GitHubLiveMigrationListStatus(final String value) {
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
    public static GitHubLiveMigrationListStatus of(final String value) {
        return VALUE_INDEX.require(value, "live migration list status");
    }
}
