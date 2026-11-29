package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@GhesVersions(since = "3.22")
@RecordBuilder
public record GitHubManageUpgradeDownloadStatusOrchestration(
        @Nullable GitHubManageUpgradeDownloadStatusOrchestrationPhase phase,
        @Nullable String errorMessage,
        @Nullable Integer maxParallel,
        @Nullable Integer queued,
        @Nullable Integer inFlight,
        @Nullable Integer completed,
        @Nullable Integer failed,
        @Nullable Integer total) {}
