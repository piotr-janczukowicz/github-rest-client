package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubDependabotMultiEcosystemGroupUpdate(
        String multiEcosystemGroup, List<GitHubDependabotUpdateJob> jobs) {
    public GitHubDependabotMultiEcosystemGroupUpdate {
        requireNonNull(multiEcosystemGroup, "multiEcosystemGroup");
        requireNonNull(jobs, "jobs");
    }
}
