package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
public enum GitHubListEnterpriseCustomPatternsDryRunStatus {
    PENDING("pending"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    FAILED("failed"),
    CANCELLED("cancelled");

    private static final EnumUtils.ValueIndex<GitHubListEnterpriseCustomPatternsDryRunStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubListEnterpriseCustomPatternsDryRunStatus.class,
                    GitHubListEnterpriseCustomPatternsDryRunStatus::value);

    private final String value;

    GitHubListEnterpriseCustomPatternsDryRunStatus(final String value) {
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
    public static GitHubListEnterpriseCustomPatternsDryRunStatus of(final String value) {
        return VALUE_INDEX.require(value, "list enterprise custom patterns dry run status");
    }
}
