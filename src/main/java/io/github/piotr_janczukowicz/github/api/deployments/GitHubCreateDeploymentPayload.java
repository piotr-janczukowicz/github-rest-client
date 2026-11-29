package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentPayloadValue;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateDeploymentPayload(
        String ref,
        @Nullable String task,
        @Nullable Boolean autoMerge,
        @Nullable List<String> requiredContexts,
        @Nullable GitHubDeploymentPayloadValue payload,
        @Nullable String environment,
        @Nullable OptionalNull<String> description,
        @Nullable Boolean transientEnvironment,
        @Nullable Boolean productionEnvironment) {
    public GitHubCreateDeploymentPayload {
        requireNonNull(ref, "ref");
        requiredContexts = ListUtils.copy(requiredContexts);
    }
}
