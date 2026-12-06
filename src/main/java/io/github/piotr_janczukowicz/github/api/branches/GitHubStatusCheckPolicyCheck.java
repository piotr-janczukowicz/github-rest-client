package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubStatusCheckPolicyCheck(
        String context,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long appId) {
    public GitHubStatusCheckPolicyCheck {
        requireNonNull(context, "context");
    }
}
