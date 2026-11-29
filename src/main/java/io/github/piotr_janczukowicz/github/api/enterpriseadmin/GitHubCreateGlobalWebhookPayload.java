package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubCreateGlobalWebhookPayload(
        String name,
        GitHubCreateGlobalWebhookPayloadConfig config,
        @Nullable List<String> events,
        @Nullable Boolean active) {
    public GitHubCreateGlobalWebhookPayload {
        requireNonNull(name, "name");
        requireNonNull(config, "config");
        events = ListUtils.copy(events);
    }
}
