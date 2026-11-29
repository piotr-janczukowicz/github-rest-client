package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateUsingTemplatePayload(
        @Nullable String owner,
        String name,
        @Nullable String description,
        @Nullable Boolean includeAllBranches,
        @JsonProperty("private") @Nullable Boolean isPrivate,
        @Nullable Map<String, Object> customProperties) {
    public GitHubCreateUsingTemplatePayload {
        requireNonNull(name, "name");
        customProperties = MapUtils.copyWithNullValues(customProperties);
    }
}
