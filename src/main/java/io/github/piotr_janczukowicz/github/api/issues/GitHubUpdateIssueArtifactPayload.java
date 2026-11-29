package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUpdateIssueArtifactPayload(
        @Nullable String name, @Nullable String body) {
    public GitHubUpdateIssueArtifactPayload {
        requireMinLength(name, 1, "name");
        requireMinLength(body, 1, "body");
        if (name == null && body == null) {
            throw new IllegalArgumentException("at least one of name or body is required");
        }
    }
}
