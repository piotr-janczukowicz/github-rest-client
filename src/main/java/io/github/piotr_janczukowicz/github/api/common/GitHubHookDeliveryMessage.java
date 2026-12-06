package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubHookDeliveryMessage(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> headers,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> payload) {}
