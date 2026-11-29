package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueReference(
        int number,
        String title,
        String state,
        @Nullable String stateReason,
        GitHubSimpleRepository repository,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIssueReferenceIssueType issueType) {
    public GitHubIssueReference {
        requireNonNull(title, "title");
        requireNonNull(state, "state");
        requireNonNull(repository, "repository");
    }
}
