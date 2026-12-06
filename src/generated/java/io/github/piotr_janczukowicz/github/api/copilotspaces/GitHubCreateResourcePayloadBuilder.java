package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCreateResourcePayloadBuilder {

    private GitHubCreateResourceType resourceType;
    private Map<String, Object> metadata;

    private GitHubCreateResourcePayloadBuilder() {}

    public static GitHubCreateResourcePayloadBuilder builder() {
        return new GitHubCreateResourcePayloadBuilder();
    }

    public static GitHubCreateResourcePayloadBuilder builder(final GitHubCreateResourcePayload from) {
        return new GitHubCreateResourcePayloadBuilder()
                .resourceType(from.resourceType())
                .metadata(from.metadata());
    }

    public GitHubCreateResourcePayloadBuilder resourceType(final GitHubCreateResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubCreateResourcePayloadBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubCreateResourcePayload build() {
        return new GitHubCreateResourcePayload(resourceType, metadata);
    }
}
