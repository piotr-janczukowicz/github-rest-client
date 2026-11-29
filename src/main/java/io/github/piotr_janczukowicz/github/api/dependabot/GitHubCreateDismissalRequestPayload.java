package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCreateDismissalRequestPayload(
        GitHubCreateDismissalRequestDismissedReason dismissedReason,
        @Nullable String dismissedComment) {
    public GitHubCreateDismissalRequestPayload {
        requireNonNull(dismissedReason, "dismissedReason");
        requireMaxLength(dismissedComment, 280, "dismissedComment");
    }
}
