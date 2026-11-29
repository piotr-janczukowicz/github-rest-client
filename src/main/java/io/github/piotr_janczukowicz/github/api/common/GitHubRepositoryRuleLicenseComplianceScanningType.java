package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubRepositoryRuleLicenseComplianceScanningType {
    LICENSE_COMPLIANCE_SCANNING("license_compliance_scanning"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleLicenseComplianceScanningType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubRepositoryRuleLicenseComplianceScanningType.class,
                    GitHubRepositoryRuleLicenseComplianceScanningType::value);

    private final String value;

    GitHubRepositoryRuleLicenseComplianceScanningType(final String value) {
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
    public static GitHubRepositoryRuleLicenseComplianceScanningType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
