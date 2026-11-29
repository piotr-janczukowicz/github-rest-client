package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubGetIssueArtifactResponseWithVersions(
        GitHubIssueArtifact artifact,
        boolean hasNextPage,
        int totalCount,
        List<GitHubGetIssueArtifactResponseWithVersionsVersion> versions)
        implements GitHubGetIssueArtifactResponse {
    public GitHubGetIssueArtifactResponseWithVersions {
        requireNonNull(artifact, "artifact");
        requireAtLeast(totalCount, 0, "totalCount");
        requireNonNull(versions, "versions");
    }
}
