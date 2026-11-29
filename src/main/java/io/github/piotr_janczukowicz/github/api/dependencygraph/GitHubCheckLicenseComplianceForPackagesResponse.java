package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCheckLicenseComplianceForPackagesResponse(
        Map<String, GitHubCheckLicenseComplianceForPackagesPurlResult> purls) {
    public GitHubCheckLicenseComplianceForPackagesResponse {
        requireNonNull(purls, "purls");
    }
}
