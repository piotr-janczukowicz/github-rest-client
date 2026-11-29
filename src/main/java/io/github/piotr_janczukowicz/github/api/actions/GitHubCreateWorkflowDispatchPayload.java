package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateWorkflowDispatchPayload(
        String ref, @Nullable Map<String, Object> inputs) {
    public GitHubCreateWorkflowDispatchPayload {
        requireNonNull(ref, "ref");
        inputs = MapUtils.copyWithNullValues(requireSizeAtMost(inputs, 25, "inputs"));
    }
}
