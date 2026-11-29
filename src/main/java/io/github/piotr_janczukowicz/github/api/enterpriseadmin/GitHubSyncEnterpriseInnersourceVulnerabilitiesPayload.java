package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload(List<GitHubOsvVulnerability> vulnerabilities) {
    public GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload {
        vulnerabilities =
                ListUtils.copyOf(requireSizeBetween(vulnerabilities, 1, 100, "vulnerabilities"), "vulnerabilities");
    }
}
