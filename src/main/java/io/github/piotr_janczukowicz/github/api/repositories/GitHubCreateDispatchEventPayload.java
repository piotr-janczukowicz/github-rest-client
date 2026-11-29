package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateDispatchEventPayload(
        String eventType, @Nullable Map<String, Object> clientPayload) {
    private static final String PARAM_EVENT_TYPE = "eventType";

    public GitHubCreateDispatchEventPayload {
        requireNonNull(eventType, PARAM_EVENT_TYPE);
        requireMaxLength(requireMinLength(eventType, 1, PARAM_EVENT_TYPE), 100, PARAM_EVENT_TYPE);
        clientPayload = MapUtils.copyWithNullValues(requireSizeAtMost(clientPayload, 10, "clientPayload"));
    }
}
