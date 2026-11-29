package io.github.piotr_janczukowicz.github.api.codescanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCodeScanningAiScanPrScan {
    ENABLED("enabled"),
    DISABLED("disabled"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodeScanningAiScanPrScan> VALUE_INDEX =
            EnumUtils.index(GitHubCodeScanningAiScanPrScan.class, GitHubCodeScanningAiScanPrScan::value);

    private final String value;

    GitHubCodeScanningAiScanPrScan(final String value) {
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
    public static GitHubCodeScanningAiScanPrScan of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
