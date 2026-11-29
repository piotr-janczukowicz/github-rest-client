package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubSetClusterDeploymentRecordsPayload(
        String logicalEnvironment,
        @Nullable String physicalEnvironment,
        List<GitHubClusterDeploymentRecordItem> deployments,
        @Nullable Boolean partialSuccess,
        @Nullable Boolean returnRecords) {
    private static final String PARAM_LOGICAL_ENVIRONMENT = "logicalEnvironment";

    public GitHubSetClusterDeploymentRecordsPayload {
        requireNonNull(logicalEnvironment, PARAM_LOGICAL_ENVIRONMENT);
        requireMaxLength(
                requireMinLength(logicalEnvironment, 1, PARAM_LOGICAL_ENVIRONMENT), 128, PARAM_LOGICAL_ENVIRONMENT);
        requireMaxLength(physicalEnvironment, 128, "physicalEnvironment");
        deployments = ListUtils.copyOf(requireSizeAtMost(deployments, 1000, "deployments"), "deployments");
    }
}
