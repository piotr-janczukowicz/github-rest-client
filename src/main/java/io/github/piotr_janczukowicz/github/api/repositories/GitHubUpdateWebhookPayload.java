package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateWebhookPayload(
        @Nullable GitHubWebhookConfig config,
        @Nullable List<String> events,
        @Nullable List<String> addEvents,
        @Nullable List<String> removeEvents,
        @Nullable Boolean active) {
    public GitHubUpdateWebhookPayload {
        events = ListUtils.copy(events);
        addEvents = ListUtils.copy(addEvents);
        removeEvents = ListUtils.copy(removeEvents);
    }
}
