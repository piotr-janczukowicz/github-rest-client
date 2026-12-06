package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddLabelsPayloadBuilder {

    private List<GitHubAddLabelsLabel> labels;

    private GitHubAddLabelsPayloadBuilder() {}

    public static GitHubAddLabelsPayloadBuilder builder() {
        return new GitHubAddLabelsPayloadBuilder();
    }

    public static GitHubAddLabelsPayloadBuilder builder(final GitHubAddLabelsPayload from) {
        return new GitHubAddLabelsPayloadBuilder()
                .labels(from.labels());
    }

    public GitHubAddLabelsPayloadBuilder labels(final List<GitHubAddLabelsLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubAddLabelsPayload build() {
        return new GitHubAddLabelsPayload(labels);
    }
}
