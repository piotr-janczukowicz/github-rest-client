package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.EpochInstant;
import io.github.piotr_janczukowicz.json.EpochUnit;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGetUsageRecordsItem(
        @Nullable String type,
        @Nullable Long userId,
        @Nullable Long enterpriseId,
        @Nullable String githubRequestId,
        @Nullable String endpoint,
        @Nullable String body,

        @JsonProperty("@timestamp") @EpochInstant(EpochUnit.MILLIS) @Nullable Instant timestamp,

        @Nullable String eventId,
        @JsonAnyGetter @JsonAnySetter Map<String, Object> additionalProperties) {
    public GitHubGetUsageRecordsItem {
        additionalProperties = MapUtils.orEmpty(additionalProperties);
    }
}
