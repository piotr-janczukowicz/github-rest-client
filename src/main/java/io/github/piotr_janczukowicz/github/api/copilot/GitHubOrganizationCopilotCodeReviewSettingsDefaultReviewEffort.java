package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String configured,
        String effective,
        String githubDefault,
        boolean editable,
        GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortManagedBy managedBy) {
    public GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffort {
        requireNonNull(effective, "effective");
        requireNonNull(githubDefault, "githubDefault");
        requireNonNull(managedBy, "managedBy");
    }
}
