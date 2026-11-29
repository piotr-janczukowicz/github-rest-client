package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubAutomationIntervalTrigger(
        List<GitHubAutomationIntervalCadence> cadence,
        @Nullable Integer hourUtc,
        @Nullable Integer dayOfWeek,
        @Nullable GitHubAutomationMinuteUtc minuteUtc,
        @Nullable GitHubAutomationWriteScope writeScope,
        @Nullable Boolean allowCopilotTriggers) {
    public GitHubAutomationIntervalTrigger {
        requireNonEmpty(cadence, "cadence");
        requireBetween(hourUtc, 0, 23, "hourUtc");
        requireBetween(dayOfWeek, 0, 6, "dayOfWeek");
    }
}
