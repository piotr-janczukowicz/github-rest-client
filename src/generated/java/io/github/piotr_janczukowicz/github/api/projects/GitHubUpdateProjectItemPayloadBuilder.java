package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateProjectItemPayloadBuilder {

    private List<GitHubUpdateProjectItemFieldPayload> fields;

    private GitHubUpdateProjectItemPayloadBuilder() {}

    public static GitHubUpdateProjectItemPayloadBuilder builder() {
        return new GitHubUpdateProjectItemPayloadBuilder();
    }

    public static GitHubUpdateProjectItemPayloadBuilder builder(final GitHubUpdateProjectItemPayload from) {
        return new GitHubUpdateProjectItemPayloadBuilder()
                .fields(from.fields());
    }

    public GitHubUpdateProjectItemPayloadBuilder fields(final List<GitHubUpdateProjectItemFieldPayload> fields) {
        this.fields = fields;
        return this;
    }

    public GitHubUpdateProjectItemPayload build() {
        return new GitHubUpdateProjectItemPayload(fields);
    }
}
