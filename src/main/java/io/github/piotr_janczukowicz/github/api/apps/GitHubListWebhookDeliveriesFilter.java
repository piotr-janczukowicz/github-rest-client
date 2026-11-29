package io.github.piotr_janczukowicz.github.api.apps;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookDeliveryStatus;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListWebhookDeliveriesFilter(@Nullable GitHubWebhookDeliveryStatus status) {
    public static GitHubListWebhookDeliveriesFilter empty() {
        return GitHubListWebhookDeliveriesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("status", status, GitHubWebhookDeliveryStatus::value)
                .build();
    }
}
