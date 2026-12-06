package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateIssueLabelDetailsBuilder {

    private Long id;
    private String name;
    private OptionalNull<String> description;
    private OptionalNull<String> color;
    private String rationale;
    private Boolean suggest;
    private GitHubIssueUpdateConfidence confidence;

    private GitHubUpdateIssueLabelDetailsBuilder() {}

    public static GitHubUpdateIssueLabelDetailsBuilder builder() {
        return new GitHubUpdateIssueLabelDetailsBuilder();
    }

    public static GitHubUpdateIssueLabelDetailsBuilder builder(final GitHubUpdateIssueLabelDetails from) {
        return new GitHubUpdateIssueLabelDetailsBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .color(from.color())
                .rationale(from.rationale())
                .suggest(from.suggest())
                .confidence(from.confidence());
    }

    public GitHubUpdateIssueLabelDetailsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateIssueLabelDetailsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateIssueLabelDetailsBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateIssueLabelDetailsBuilder color(final OptionalNull<String> color) {
        this.color = color;
        return this;
    }

    public GitHubUpdateIssueLabelDetailsBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubUpdateIssueLabelDetailsBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubUpdateIssueLabelDetailsBuilder confidence(final GitHubIssueUpdateConfidence confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubUpdateIssueLabelDetails build() {
        return new GitHubUpdateIssueLabelDetails(id, name, description, color, rationale, suggest, confidence);
    }
}
