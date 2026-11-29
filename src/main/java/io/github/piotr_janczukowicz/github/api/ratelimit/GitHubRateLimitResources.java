package io.github.piotr_janczukowicz.github.api.ratelimit;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRateLimitResources(
        GitHubRateLimit core,
        @Nullable GitHubRateLimit graphql,
        GitHubRateLimit search,
        @Nullable GitHubRateLimit codeSearch,
        @Nullable GitHubRateLimit sourceImport,
        @Nullable GitHubRateLimit integrationManifest,
        @Nullable GitHubRateLimit actionsRunnerRegistration,
        @Nullable GitHubRateLimit scim,
        @Nullable GitHubRateLimit dependencySnapshots,
        @Nullable GitHubRateLimit dependencySbom,
        @Nullable GitHubRateLimit codeScanningAutofix,
        @Nullable GitHubRateLimit copilotUsageRecords) {
    public GitHubRateLimitResources {
        requireNonNull(core, "core");
        requireNonNull(search, "search");
    }
}
