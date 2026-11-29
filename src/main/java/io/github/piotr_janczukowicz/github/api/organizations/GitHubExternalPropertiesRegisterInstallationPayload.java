package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubExternalPropertiesRegisterInstallationPayload(
        @Nullable Long installationId, String displayName) {
    private static final String PARAM_DISPLAY_NAME = "displayName";

    public GitHubExternalPropertiesRegisterInstallationPayload {
        requireNonNull(displayName, PARAM_DISPLAY_NAME);
        requireMatches(
                requireMaxLength(requireMinLength(displayName, 1, PARAM_DISPLAY_NAME), 15, PARAM_DISPLAY_NAME),
                GitHubSchemaPatterns.EXTERNAL_PROPERTIES_DISPLAY_NAME,
                PARAM_DISPLAY_NAME);
    }
}
