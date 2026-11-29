package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReviewPatGrantRequestPayload(
        GitHubOrganizationPatGrantReviewAction action,
        @Nullable OptionalNull<String> reason) {
    public GitHubReviewPatGrantRequestPayload {
        requireNonNull(action, "action");
        if (reason != null) {
            requireMaxLength(reason.value(), 1024, "reason");
        }
    }
}
