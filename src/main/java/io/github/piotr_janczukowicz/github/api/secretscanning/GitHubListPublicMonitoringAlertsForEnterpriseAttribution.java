package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubListPublicMonitoringAlertsForEnterpriseAttribution {
    MEMBER_ACTIVITY("member_activity"),
    VERIFIED_DOMAIN("verified_domain");

    private static final EnumUtils.ValueIndex<GitHubListPublicMonitoringAlertsForEnterpriseAttribution> VALUE_INDEX =
            EnumUtils.index(
                    GitHubListPublicMonitoringAlertsForEnterpriseAttribution.class,
                    GitHubListPublicMonitoringAlertsForEnterpriseAttribution::value);

    private final String value;

    GitHubListPublicMonitoringAlertsForEnterpriseAttribution(final String value) {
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
    public static GitHubListPublicMonitoringAlertsForEnterpriseAttribution of(final String value) {
        return VALUE_INDEX.require(value, "list public monitoring alerts for enterprise attribution");
    }
}
