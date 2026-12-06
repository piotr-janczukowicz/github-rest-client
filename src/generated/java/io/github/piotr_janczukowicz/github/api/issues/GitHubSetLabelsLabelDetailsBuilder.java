package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetLabelsLabelDetailsBuilder {

    private String name;

    private GitHubSetLabelsLabelDetailsBuilder() {}

    public static GitHubSetLabelsLabelDetailsBuilder builder() {
        return new GitHubSetLabelsLabelDetailsBuilder();
    }

    public static GitHubSetLabelsLabelDetailsBuilder builder(final GitHubSetLabelsLabelDetails from) {
        return new GitHubSetLabelsLabelDetailsBuilder()
                .name(from.name());
    }

    public GitHubSetLabelsLabelDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSetLabelsLabelDetails build() {
        return new GitHubSetLabelsLabelDetails(name);
    }
}
