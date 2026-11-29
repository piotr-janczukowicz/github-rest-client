package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
@Deprecated
public record GitHubImport(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String vcs,
        @Nullable GitHubImportLfsPreference useLfs,
        String vcsUrl,
        @Nullable String svcRoot,
        @Nullable String tfvcProject,
        GitHubImportStatus status,
        @Nullable String statusText,
        @Nullable String failedStep,
        @Nullable String errorMessage,
        @Nullable Integer importPercent,
        @Nullable Integer commitCount,
        @Nullable Integer pushPercent,
        @Nullable Boolean hasLargeFiles,
        @Nullable Long largeFilesSize,
        @Nullable Integer largeFilesCount,
        @Nullable List<GitHubImportProjectChoice> projectChoices,
        @Nullable String message,
        @Nullable Integer authorsCount,
        String url,
        String htmlUrl,
        String authorsUrl,
        String repositoryUrl,
        @Nullable String svnRoot) {
    public GitHubImport {
        requireNonNull(vcsUrl, "vcsUrl");
        requireNonNull(status, "status");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(authorsUrl, "authorsUrl");
        requireNonNull(repositoryUrl, "repositoryUrl");
    }
}
