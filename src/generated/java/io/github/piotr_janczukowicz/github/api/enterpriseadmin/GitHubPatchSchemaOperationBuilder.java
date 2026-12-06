package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPatchSchemaOperationBuilder {

    private GitHubPatchSchemaOperationOp op;
    private String path;
    private String value;

    private GitHubPatchSchemaOperationBuilder() {}

    public static GitHubPatchSchemaOperationBuilder builder() {
        return new GitHubPatchSchemaOperationBuilder();
    }

    public static GitHubPatchSchemaOperationBuilder builder(final GitHubPatchSchemaOperation from) {
        return new GitHubPatchSchemaOperationBuilder()
                .op(from.op())
                .path(from.path())
                .value(from.value());
    }

    public GitHubPatchSchemaOperationBuilder op(final GitHubPatchSchemaOperationOp op) {
        this.op = op;
        return this;
    }

    public GitHubPatchSchemaOperationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubPatchSchemaOperationBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubPatchSchemaOperation build() {
        return new GitHubPatchSchemaOperation(op, path, value);
    }
}
