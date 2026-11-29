package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubCreateUsageReportExportPayloadReportType {
    DETAILED("detailed"),
    SUMMARIZED("summarized"),
    PREMIUM_REQUEST("premium_request"),
    AI_CREDIT("ai_credit");

    private static final EnumUtils.ValueIndex<GitHubCreateUsageReportExportPayloadReportType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCreateUsageReportExportPayloadReportType.class,
                    GitHubCreateUsageReportExportPayloadReportType::value);

    private final String value;

    GitHubCreateUsageReportExportPayloadReportType(final String value) {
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
    public static GitHubCreateUsageReportExportPayloadReportType of(final String value) {
        return VALUE_INDEX.require(value, "create usage report export payload report type");
    }
}
