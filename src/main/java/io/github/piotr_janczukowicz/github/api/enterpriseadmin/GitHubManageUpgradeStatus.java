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
public record GitHubManageUpgradeStatus(
        @Nullable String hostname,
        @Nullable String uuid,
        @Nullable String releaseVersion,
        @Nullable String releaseSha,
        @Nullable GitHubManageUpgradeStatusStatus status,
        @Nullable GitHubManageUpgradeStatusPreUpgradeStatus preUpgradeStatus,
        @Nullable String upgradeLastCompletedStep,
        @Nullable Boolean isRunning,
        @Nullable Boolean failed,
        @Nullable List<GitHubManageUpgradeStatusStep> steps,
        @Nullable List<String> messages,
        @Nullable String error) {}
