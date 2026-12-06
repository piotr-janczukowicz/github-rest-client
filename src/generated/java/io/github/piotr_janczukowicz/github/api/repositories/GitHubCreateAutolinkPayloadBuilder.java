package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateAutolinkPayloadBuilder {

    private String keyPrefix;
    private String urlTemplate;
    private Boolean isAlphanumeric;

    private GitHubCreateAutolinkPayloadBuilder() {}

    public static GitHubCreateAutolinkPayloadBuilder builder() {
        return new GitHubCreateAutolinkPayloadBuilder();
    }

    public static GitHubCreateAutolinkPayloadBuilder builder(final GitHubCreateAutolinkPayload from) {
        return new GitHubCreateAutolinkPayloadBuilder()
                .keyPrefix(from.keyPrefix())
                .urlTemplate(from.urlTemplate())
                .isAlphanumeric(from.isAlphanumeric());
    }

    public GitHubCreateAutolinkPayloadBuilder keyPrefix(final String keyPrefix) {
        this.keyPrefix = keyPrefix;
        return this;
    }

    public GitHubCreateAutolinkPayloadBuilder urlTemplate(final String urlTemplate) {
        this.urlTemplate = urlTemplate;
        return this;
    }

    public GitHubCreateAutolinkPayloadBuilder isAlphanumeric(final Boolean isAlphanumeric) {
        this.isAlphanumeric = isAlphanumeric;
        return this;
    }

    public GitHubCreateAutolinkPayload build() {
        return new GitHubCreateAutolinkPayload(keyPrefix, urlTemplate, isAlphanumeric);
    }
}
