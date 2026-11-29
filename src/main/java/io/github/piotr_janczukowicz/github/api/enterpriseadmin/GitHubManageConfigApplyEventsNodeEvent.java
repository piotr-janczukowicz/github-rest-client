package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageConfigApplyEventsNodeEvent(
        @Nullable Instant timestamp,

        @Nullable String severityText,
        @Nullable String body,
        @Nullable String eventName,
        @Nullable String topology,
        @Nullable String hostname,
        @Nullable String configRunId,
        @Nullable String traceId,
        @Nullable String spanId,
        @Nullable String spanParentId,
        @Nullable Integer spanDepth) {}
