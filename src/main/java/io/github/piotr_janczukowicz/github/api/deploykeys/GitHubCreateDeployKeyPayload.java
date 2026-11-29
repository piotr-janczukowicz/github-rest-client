package io.github.piotr_janczukowicz.github.api.deploykeys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateDeployKeyPayload(
        @Nullable String title, String key, @Nullable Boolean readOnly) {
    public GitHubCreateDeployKeyPayload {
        requireNonNull(key, "key");
    }
}
