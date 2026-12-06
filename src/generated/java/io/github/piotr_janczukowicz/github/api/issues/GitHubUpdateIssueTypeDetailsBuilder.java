package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateIssueTypeDetailsBuilder {

    private OptionalNull<String> value;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;

    private GitHubUpdateIssueTypeDetailsBuilder() {}

    public static GitHubUpdateIssueTypeDetailsBuilder builder() {
        return new GitHubUpdateIssueTypeDetailsBuilder();
    }

    public static GitHubUpdateIssueTypeDetailsBuilder builder(final GitHubUpdateIssueTypeDetails from) {
        return new GitHubUpdateIssueTypeDetailsBuilder()
                .value(from.value())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence());
    }

    public GitHubUpdateIssueTypeDetailsBuilder value(final OptionalNull<String> value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateIssueTypeDetailsBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubUpdateIssueTypeDetailsBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubUpdateIssueTypeDetailsBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubUpdateIssueTypeDetails build() {
        return new GitHubUpdateIssueTypeDetails(value, rationale, suggest, confidence);
    }
}
