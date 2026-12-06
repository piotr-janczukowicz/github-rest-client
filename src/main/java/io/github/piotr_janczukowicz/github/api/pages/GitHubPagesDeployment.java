package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPagesDeployment(
        GitHubPagesDeploymentId id,
        String statusUrl,
        String pageUrl,
        @Nullable String previewUrl) {
    public GitHubPagesDeployment {
        requireNonNull(id, "id");
        requireNonNull(statusUrl, "statusUrl");
        requireNonNull(pageUrl, "pageUrl");
    }
}
