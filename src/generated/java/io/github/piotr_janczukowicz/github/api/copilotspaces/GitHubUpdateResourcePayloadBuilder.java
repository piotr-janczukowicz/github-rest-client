package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubUpdateResourcePayloadBuilder {

    private Map<String, Object> metadata;

    private GitHubUpdateResourcePayloadBuilder() {}

    public static GitHubUpdateResourcePayloadBuilder builder() {
        return new GitHubUpdateResourcePayloadBuilder();
    }

    public static GitHubUpdateResourcePayloadBuilder builder(final GitHubUpdateResourcePayload from) {
        return new GitHubUpdateResourcePayloadBuilder()
                .metadata(from.metadata());
    }

    public GitHubUpdateResourcePayloadBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubUpdateResourcePayload build() {
        return new GitHubUpdateResourcePayload(metadata);
    }
}
