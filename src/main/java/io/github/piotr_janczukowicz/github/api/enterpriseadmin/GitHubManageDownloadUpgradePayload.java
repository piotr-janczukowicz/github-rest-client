package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@GhesVersions(since = "3.22")
@RecordBuilder
public record GitHubManageDownloadUpgradePayload(
        @Nullable String version,
        @Nullable Boolean force,
        @Nullable List<String> uuids,
        @Nullable Integer maxParallel,
        @Nullable String nodeTimeout,
        @Nullable Integer maxAttempts) {
    public GitHubManageDownloadUpgradePayload {
        uuids = ListUtils.copy(uuids);
        requireAtLeast(maxParallel, 0, "maxParallel");
        requireBetween(maxAttempts, 0, 5, "maxAttempts");
    }
}
