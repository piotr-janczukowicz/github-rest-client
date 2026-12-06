package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateAttributeForUserPayloadBuilder {

    private List<String> schemas;
    private List<GitHubUpdateAttributeForUserOperation> operations;

    private GitHubUpdateAttributeForUserPayloadBuilder() {}

    public static GitHubUpdateAttributeForUserPayloadBuilder builder() {
        return new GitHubUpdateAttributeForUserPayloadBuilder();
    }

    public static GitHubUpdateAttributeForUserPayloadBuilder builder(final GitHubUpdateAttributeForUserPayload from) {
        return new GitHubUpdateAttributeForUserPayloadBuilder()
                .schemas(from.schemas())
                .operations(from.operations());
    }

    public GitHubUpdateAttributeForUserPayloadBuilder schemas(final List<String> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubUpdateAttributeForUserPayloadBuilder operations(final List<GitHubUpdateAttributeForUserOperation> operations) {
        this.operations = operations;
        return this;
    }

    public GitHubUpdateAttributeForUserPayload build() {
        return new GitHubUpdateAttributeForUserPayload(schemas, operations);
    }
}
