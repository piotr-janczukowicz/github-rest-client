package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateAttributeForUserOperationBuilder {

    private GitHubUpdateAttributeForUserOperationOp op;
    private String path;
    private GitHubUpdateAttributeForUserValue value;

    private GitHubUpdateAttributeForUserOperationBuilder() {}

    public static GitHubUpdateAttributeForUserOperationBuilder builder() {
        return new GitHubUpdateAttributeForUserOperationBuilder();
    }

    public static GitHubUpdateAttributeForUserOperationBuilder builder(final GitHubUpdateAttributeForUserOperation from) {
        return new GitHubUpdateAttributeForUserOperationBuilder()
                .op(from.op())
                .path(from.path())
                .value(from.value());
    }

    public GitHubUpdateAttributeForUserOperationBuilder op(final GitHubUpdateAttributeForUserOperationOp op) {
        this.op = op;
        return this;
    }

    public GitHubUpdateAttributeForUserOperationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubUpdateAttributeForUserOperationBuilder value(final GitHubUpdateAttributeForUserValue value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateAttributeForUserOperation build() {
        return new GitHubUpdateAttributeForUserOperation(op, path, value);
    }
}
