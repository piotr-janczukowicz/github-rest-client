package io.github.piotr_janczukowicz.github.api.dependencygraph;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHEC)
public enum GitHubCheckLicenseComplianceForPackagesPurlResultReason {
    ALLOWED_LICENSE("allowed_license"),
    ALLOWED_PACKAGE("allowed_package"),
    DENIED_LICENSE("denied_license"),
    UNSUPPORTED_PACKAGE_ECOSYSTEM("unsupported_package_ecosystem"),
    UNKNOWN("unknown"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCheckLicenseComplianceForPackagesPurlResultReason> VALUE_INDEX =
            EnumUtils.index(
                    GitHubCheckLicenseComplianceForPackagesPurlResultReason.class,
                    GitHubCheckLicenseComplianceForPackagesPurlResultReason::value);

    private final String value;

    GitHubCheckLicenseComplianceForPackagesPurlResultReason(final String value) {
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
    public static GitHubCheckLicenseComplianceForPackagesPurlResultReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
