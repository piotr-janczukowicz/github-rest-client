package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
@GhesVersions(since = "3.22")
public enum GitHubManageUpgradeDownloadStatusNodeStatus {
    NOT_STARTED("not_started"),
    DOWNLOADING("downloading"),
    COMPLETED("completed"),
    FAILED("failed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubManageUpgradeDownloadStatusNodeStatus> VALUE_INDEX =
            EnumUtils.index(
                    GitHubManageUpgradeDownloadStatusNodeStatus.class,
                    GitHubManageUpgradeDownloadStatusNodeStatus::value);

    private final String value;

    GitHubManageUpgradeDownloadStatusNodeStatus(final String value) {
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
    public static GitHubManageUpgradeDownloadStatusNodeStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
