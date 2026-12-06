package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCodeQualityFindingBuilder {

    private int number;
    private GitHubCodeQualityFindingState state;
    private String url;
    private GitHubCodeQualityFindingRule rule;
    private GitHubCodeQualityFindingLocation location;
    private GitHubCodeQualityFindingMessage message;
    private Instant createdAt;

    private GitHubCodeQualityFindingBuilder() {}

    public static GitHubCodeQualityFindingBuilder builder() {
        return new GitHubCodeQualityFindingBuilder();
    }

    public static GitHubCodeQualityFindingBuilder builder(final GitHubCodeQualityFinding from) {
        return new GitHubCodeQualityFindingBuilder()
                .number(from.number())
                .state(from.state())
                .url(from.url())
                .rule(from.rule())
                .location(from.location())
                .message(from.message())
                .createdAt(from.createdAt());
    }

    public GitHubCodeQualityFindingBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubCodeQualityFindingBuilder state(final GitHubCodeQualityFindingState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeQualityFindingBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeQualityFindingBuilder rule(final GitHubCodeQualityFindingRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubCodeQualityFindingBuilder location(final GitHubCodeQualityFindingLocation location) {
        this.location = location;
        return this;
    }

    public GitHubCodeQualityFindingBuilder message(final GitHubCodeQualityFindingMessage message) {
        this.message = message;
        return this;
    }

    public GitHubCodeQualityFindingBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeQualityFinding build() {
        return new GitHubCodeQualityFinding(number, state, url, rule, location, message, createdAt);
    }
}
