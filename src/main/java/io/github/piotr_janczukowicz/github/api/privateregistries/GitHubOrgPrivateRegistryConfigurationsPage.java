package io.github.piotr_janczukowicz.github.api.privateregistries;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgPrivateRegistryConfigurationsPage(
        int totalCount, List<GitHubOrgPrivateRegistryConfiguration> configurations) {
    public GitHubOrgPrivateRegistryConfigurationsPage {
        requireNonNull(configurations, "configurations");
    }
}
