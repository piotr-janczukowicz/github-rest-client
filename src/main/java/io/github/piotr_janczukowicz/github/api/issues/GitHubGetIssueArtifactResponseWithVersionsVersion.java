package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetIssueArtifactResponseWithVersionsVersion(
        int version,
        String name,
        String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String bodyHtml,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubGetIssueArtifactResponseWithVersionsVersionActor actor) {
    public GitHubGetIssueArtifactResponseWithVersionsVersion {
        requireNonNull(name, "name");
        requireNonNull(body, "body");
    }
}
