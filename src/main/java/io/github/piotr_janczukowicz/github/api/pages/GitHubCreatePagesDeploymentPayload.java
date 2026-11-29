package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreatePagesDeploymentPayload(
        @Nullable Long artifactId,

        @Nullable String artifactUrl,
        @Nullable String environment,
        String pagesBuildVersion,
        String oidcToken) {
    public GitHubCreatePagesDeploymentPayload {
        requireNonNull(pagesBuildVersion, "pagesBuildVersion");
        requireNonNull(oidcToken, "oidcToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code oidcToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubCreatePagesDeploymentPayload[artifactId=" + artifactId + ", artifactUrl=" + artifactUrl
                + ", environment=" + environment + ", pagesBuildVersion=" + pagesBuildVersion
                + ", oidcToken=<redacted>]";
    }
}
