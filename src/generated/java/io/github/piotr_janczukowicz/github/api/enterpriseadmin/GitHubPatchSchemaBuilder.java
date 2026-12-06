package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPatchSchemaBuilder {

    private List<GitHubPatchSchemaOperation> operations;
    private List<GitHubPatchOpSchemaUrn> schemas;

    private GitHubPatchSchemaBuilder() {}

    public static GitHubPatchSchemaBuilder builder() {
        return new GitHubPatchSchemaBuilder();
    }

    public static GitHubPatchSchemaBuilder builder(final GitHubPatchSchema from) {
        return new GitHubPatchSchemaBuilder()
                .operations(from.operations())
                .schemas(from.schemas());
    }

    public GitHubPatchSchemaBuilder operations(final List<GitHubPatchSchemaOperation> operations) {
        this.operations = operations;
        return this;
    }

    public GitHubPatchSchemaBuilder schemas(final List<GitHubPatchOpSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubPatchSchema build() {
        return new GitHubPatchSchema(operations, schemas);
    }
}
