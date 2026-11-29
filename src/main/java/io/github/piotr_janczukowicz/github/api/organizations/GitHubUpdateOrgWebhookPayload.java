package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateOrgWebhookPayload(
        @Nullable GitHubUpdateOrgWebhookConfig config,
        @Nullable List<String> events,
        @Nullable Boolean active,
        @Nullable String name) {
    public GitHubUpdateOrgWebhookPayload {
        events = ListUtils.copy(events);
    }
}
