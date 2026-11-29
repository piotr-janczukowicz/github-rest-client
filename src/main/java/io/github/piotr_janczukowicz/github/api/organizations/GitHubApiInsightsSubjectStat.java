package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubApiInsightsSubjectStat(
        @Nullable String subjectType,
        @Nullable String subjectName,
        @Nullable Long subjectId,
        @Nullable Integer totalRequestCount,
        @Nullable Integer rateLimitedRequestCount,

        @Nullable Instant lastRateLimitedTimestamp,

        @Nullable Instant lastRequestTimestamp) {}
