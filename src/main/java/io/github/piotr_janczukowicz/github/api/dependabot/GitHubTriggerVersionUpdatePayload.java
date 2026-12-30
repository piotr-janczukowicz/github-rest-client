package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubTriggerVersionUpdatePayload(
        String packageEcosystem, String directory, @Nullable String targetBranch) {
    private static final String PARAM_PACKAGE_ECOSYSTEM = "packageEcosystem";
    private static final String PARAM_DIRECTORY = "directory";

    public GitHubTriggerVersionUpdatePayload {
        requireNonNull(packageEcosystem, PARAM_PACKAGE_ECOSYSTEM);
        requireMaxLength(requireMinLength(packageEcosystem, 1, PARAM_PACKAGE_ECOSYSTEM), 100, PARAM_PACKAGE_ECOSYSTEM);
        requireNonNull(directory, PARAM_DIRECTORY);
        requireMaxLength(requireMinLength(directory, 1, PARAM_DIRECTORY), 1024, PARAM_DIRECTORY);
        requireMaxLength(requireMinLength(targetBranch, 1, "targetBranch"), 255, "targetBranch");
    }
}
