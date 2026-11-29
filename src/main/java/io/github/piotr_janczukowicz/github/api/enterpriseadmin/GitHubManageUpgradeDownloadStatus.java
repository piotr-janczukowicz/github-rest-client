package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@GhesVersions(since = "3.22")
@RecordBuilder
public record GitHubManageUpgradeDownloadStatus(
        @Nullable String downloadId,
        @Nullable String packageName,
        @Nullable GitHubManageUpgradeDownloadStatusStatus status,
        @Nullable String errorMessage,
        @Nullable List<GitHubManageUpgradeDownloadStatusNode> nodes,
        @Nullable GitHubManageUpgradeDownloadStatusOrchestration orchestration) {}
