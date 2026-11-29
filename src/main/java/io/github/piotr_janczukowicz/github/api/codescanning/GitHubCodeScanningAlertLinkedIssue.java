package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningAlertLinkedIssue(
        int number,
        String title,
        String state,
        String url,
        String htmlUrl,
        GitHubSimpleRepository repository,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubIssueType issueType) {
    public GitHubCodeScanningAlertLinkedIssue {
        requireNonNull(title, "title");
        requireNonNull(state, "state");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(repository, "repository");
    }
}
