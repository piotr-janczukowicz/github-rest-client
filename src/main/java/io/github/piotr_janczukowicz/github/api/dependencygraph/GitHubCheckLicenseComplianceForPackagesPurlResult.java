package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCheckLicenseComplianceForPackagesPurlResult(
        GitHubCheckLicenseComplianceForPackagesPurlResultStatus status,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String license,
        GitHubCheckLicenseComplianceForPackagesPurlResultReason reason) {
    public GitHubCheckLicenseComplianceForPackagesPurlResult {
        requireNonNull(status, "status");
        requireNonNull(reason, "reason");
    }
}
