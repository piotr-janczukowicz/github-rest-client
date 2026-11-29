package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubHookDeliveryMessage(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> headers,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Map<String, Object> payload) {}
