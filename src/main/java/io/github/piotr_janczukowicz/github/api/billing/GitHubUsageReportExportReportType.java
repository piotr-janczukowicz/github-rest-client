package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubUsageReportExportReportType {
    DETAILED("detailed"),
    SUMMARIZED("summarized"),
    PREMIUM_REQUEST("premium_request"),
    AI_CREDIT("ai_credit"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubUsageReportExportReportType> VALUE_INDEX =
            EnumUtils.index(GitHubUsageReportExportReportType.class, GitHubUsageReportExportReportType::value);

    private final String value;

    GitHubUsageReportExportReportType(final String value) {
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
    public static GitHubUsageReportExportReportType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
