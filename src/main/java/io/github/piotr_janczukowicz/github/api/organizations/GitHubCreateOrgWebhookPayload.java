package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateOrgWebhookPayload(
        String name,
        GitHubCreateOrgWebhookConfig config,
        @Nullable List<String> events,
        @Nullable Boolean active) {
    public GitHubCreateOrgWebhookPayload {
        requireNonNull(name, "name");
        requireNonNull(config, "config");
        events = ListUtils.copy(events);
    }
}
