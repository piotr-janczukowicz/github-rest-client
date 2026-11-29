package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
@GhesVersions(since = "3.22")
public enum GitHubManageApplyUpgradePayloadPhase {
    PRE_UPGRADE("pre-upgrade"),
    UPGRADE("upgrade");

    private static final EnumUtils.ValueIndex<GitHubManageApplyUpgradePayloadPhase> VALUE_INDEX =
            EnumUtils.index(GitHubManageApplyUpgradePayloadPhase.class, GitHubManageApplyUpgradePayloadPhase::value);

    private final String value;

    GitHubManageApplyUpgradePayloadPhase(final String value) {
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
    public static GitHubManageApplyUpgradePayloadPhase of(final String value) {
        return VALUE_INDEX.require(value, "manage apply upgrade payload phase");
    }
}
