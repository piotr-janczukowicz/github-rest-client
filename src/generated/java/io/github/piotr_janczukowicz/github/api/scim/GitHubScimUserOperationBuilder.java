package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubScimUserOperationBuilder {

    private GitHubScimUserOperationOp op;
    private String path;
    private GitHubScimOperationValue value;

    private GitHubScimUserOperationBuilder() {}

    public static GitHubScimUserOperationBuilder builder() {
        return new GitHubScimUserOperationBuilder();
    }

    public static GitHubScimUserOperationBuilder builder(final GitHubScimUserOperation from) {
        return new GitHubScimUserOperationBuilder()
                .op(from.op())
                .path(from.path())
                .value(from.value());
    }

    public GitHubScimUserOperationBuilder op(final GitHubScimUserOperationOp op) {
        this.op = op;
        return this;
    }

    public GitHubScimUserOperationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubScimUserOperationBuilder value(final GitHubScimOperationValue value) {
        this.value = value;
        return this;
    }

    public GitHubScimUserOperation build() {
        return new GitHubScimUserOperation(op, path, value);
    }
}
