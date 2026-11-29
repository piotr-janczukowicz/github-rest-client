package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCreateHostedRunnerForEnterprisePayload(
        String name,
        GitHubCreateHostedRunnerEnterpriseImage image,
        String size,
        long runnerGroupId,
        @Nullable Integer maximumRunners,
        @Nullable Boolean enableStaticIp,
        @Nullable Boolean imageGen) {
    private static final String PARAM_NAME = "name";

    public GitHubCreateHostedRunnerForEnterprisePayload {
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 64, PARAM_NAME);
        requireNonNull(image, "image");
        requireNonNull(size, "size");
    }
}
