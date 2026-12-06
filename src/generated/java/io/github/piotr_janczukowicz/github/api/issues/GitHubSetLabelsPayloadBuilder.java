package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetLabelsPayloadBuilder {

    private List<GitHubSetLabelsLabel> labels;

    private GitHubSetLabelsPayloadBuilder() {}

    public static GitHubSetLabelsPayloadBuilder builder() {
        return new GitHubSetLabelsPayloadBuilder();
    }

    public static GitHubSetLabelsPayloadBuilder builder(final GitHubSetLabelsPayload from) {
        return new GitHubSetLabelsPayloadBuilder()
                .labels(from.labels());
    }

    public GitHubSetLabelsPayloadBuilder labels(final List<GitHubSetLabelsLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubSetLabelsPayload build() {
        return new GitHubSetLabelsPayload(labels);
    }
}
