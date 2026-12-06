package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateProjectItemFieldPayloadBuilder {

    private long id;
    private OptionalNull<GitHubUpdateProjectItemFieldValue> value;

    private GitHubUpdateProjectItemFieldPayloadBuilder() {}

    public static GitHubUpdateProjectItemFieldPayloadBuilder builder() {
        return new GitHubUpdateProjectItemFieldPayloadBuilder();
    }

    public static GitHubUpdateProjectItemFieldPayloadBuilder builder(final GitHubUpdateProjectItemFieldPayload from) {
        return new GitHubUpdateProjectItemFieldPayloadBuilder()
                .id(from.id())
                .value(from.value());
    }

    public GitHubUpdateProjectItemFieldPayloadBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubUpdateProjectItemFieldPayloadBuilder value(final OptionalNull<GitHubUpdateProjectItemFieldValue> value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateProjectItemFieldPayload build() {
        return new GitHubUpdateProjectItemFieldPayload(id, value);
    }
}
