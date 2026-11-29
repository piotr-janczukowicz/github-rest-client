package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubRepositoryRuleCodeCoverageParameters(
        @Nullable Double maxCoverageDrop, @Nullable Double minimumCoverage) {
    public GitHubRepositoryRuleCodeCoverageParameters {
        requireBetween(maxCoverageDrop, 0.0, 100.0, "maxCoverageDrop");
        requireBetween(minimumCoverage, 0.0, 100.0, "minimumCoverage");
    }
}
