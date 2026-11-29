package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubMergeBranchPayload(
        String base, String head, @Nullable String commitMessage) {
    public GitHubMergeBranchPayload {
        requireNonNull(base, "base");
        requireNonNull(head, "head");
    }
}
