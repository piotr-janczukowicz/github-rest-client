package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan {
    ENABLED("enabled"),
    DISABLED("disabled");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan>
            VALUE_INDEX = EnumUtils.index(
                    GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan.class,
                    GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan::value);

    private final String value;

    GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan(final String value) {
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
    public static GitHubCodeScanningAiScanEnablementUpdateScheduledRepositoryScan of(final String value) {
        return VALUE_INDEX.require(value, "code scanning ai scan enablement update scheduled repository scan");
    }
}
