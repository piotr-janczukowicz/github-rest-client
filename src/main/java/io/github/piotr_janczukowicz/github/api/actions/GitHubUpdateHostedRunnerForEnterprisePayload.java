package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateHostedRunnerForEnterprisePayload(
        @Nullable String name,
        @Nullable Long runnerGroupId,
        @Nullable Integer maximumRunners,
        @Nullable Boolean enableStaticIp,
        @Nullable String size,
        @Nullable GitHubUpdateHostedRunnerEnterpriseImageSource imageSource,
        @Nullable String imageId,
        @Nullable OptionalNull<String> imageVersion,
        @Nullable Boolean imageGen) {
    public GitHubUpdateHostedRunnerForEnterprisePayload {
        requireMaxLength(requireMinLength(name, 1, "name"), 64, "name");
    }
}
